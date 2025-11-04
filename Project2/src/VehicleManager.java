import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages all vehicle operations including CRUD and file I/O
 * @author Prince Charles
 * @course Object-Oriented Programming
 * @instructor Mr Idris
 */
public class VehicleManager {
    // Instance variables
    private List<Vehicle> vehicles;
    private static final String DATA_FILE = "vehicles.txt";

    /**
     * Constructor - initializes manager and loads data from file
     */
    public VehicleManager() {
        this.vehicles = new ArrayList<>();
        loadFromFile(DATA_FILE);
    }

    /**
     * Adds a new vehicle to the system
     * @param vehicle Vehicle to add
     */
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        saveToFile(DATA_FILE);
    }

    /**
     * Finds a vehicle by its ID
     * @param vehicleId ID of the vehicle to find
     * @return Optional containing the vehicle if found
     */
    public Optional<Vehicle> findVehicle(String vehicleId) {
        return vehicles.stream()
                .filter(v -> v.getVehicleId().equalsIgnoreCase(vehicleId))
                .findFirst();
    }

    /**
     * Adds a maintenance record to a specific vehicle
     * @param vehicleId ID of the vehicle
     * @param record Maintenance record to add
     */
    public void addMaintenanceToVehicle(String vehicleId, MaintenanceRecord record) {
        Optional<Vehicle> vehicleOpt = findVehicle(vehicleId);
        if (vehicleOpt.isPresent()) {
            vehicleOpt.get().addMaintenance(record);
            saveToFile(DATA_FILE);
        }
    }

    /**
     * Displays all registered vehicles
     */
    public void viewAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("ALL REGISTERED VEHICLES");
        System.out.println("=".repeat(80));
        for (int i = 0; i < vehicles.size(); i++) {
            System.out.println((i + 1) + ". " + vehicles.get(i));
        }
        System.out.println("=".repeat(80));
    }

    /**
     * Displays maintenance history for a specific vehicle
     * @param vehicleId ID of the vehicle
     */
    public void viewVehicleMaintenance(String vehicleId) {
        Optional<Vehicle> vehicleOpt = findVehicle(vehicleId);
        if (vehicleOpt.isEmpty()) {
            System.out.println("❌ Vehicle not found!");
            return;
        }

        Vehicle vehicle = vehicleOpt.get();
        List<MaintenanceRecord> records = vehicle.getMaintenanceRecords();

        System.out.println("\n" + "=".repeat(80));
        System.out.println("MAINTENANCE HISTORY");
        System.out.println("=".repeat(80));
        System.out.println("Vehicle: " + vehicle.getModel() + " (" + vehicle.getYear() + ")");
        System.out.println("Owner: " + vehicle.getOwnerName());
        System.out.println("Vehicle ID: " + vehicle.getVehicleId());
        System.out.println("-".repeat(80));

        if (records.isEmpty()) {
            System.out.println("No maintenance records found.");
        } else {
            for (int i = 0; i < records.size(); i++) {
                System.out.println((i + 1) + ". " + records.get(i));
            }
            System.out.println("-".repeat(80));
            System.out.println("TOTAL MAINTENANCE COST: ₦" + String.format("%.2f", vehicle.getTotalMaintenanceCost()));
        }
        System.out.println("=".repeat(80));
    }

    /**
     * Gets all vehicles in the system
     * @return List of all vehicles
     */
    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(vehicles);
    }

    /**
     * Saves all vehicles and their maintenance records to file
     * Uses BufferedWriter for efficient file writing
     * @param filename Name of the file to save to
     */
    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Vehicle vehicle : vehicles) {
                // Write vehicle data
                writer.write("VEHICLE:" + vehicle.toFileString());
                writer.newLine();

                // Write all maintenance records for this vehicle
                for (MaintenanceRecord record : vehicle.getMaintenanceRecords()) {
                    writer.write("MAINTENANCE:" + record.toFileString());
                    writer.newLine();
                }
            }
            System.out.println("💾 Data saved successfully to " + filename);
        } catch (IOException e) {
            System.err.println("❌ Error saving data: " + e.getMessage());
        }
    }

    /**
     * Loads all vehicles and maintenance records from file
     * Uses BufferedReader for efficient file reading
     * @param filename Name of the file to load from
     */
    public void loadFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("📂 No existing data file found. Starting fresh.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            Vehicle currentVehicle = null;
            int vehicleCount = 0;
            int maintenanceCount = 0;

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("VEHICLE:")) {
                    String data = line.substring(8);
                    currentVehicle = Vehicle.fromFileString(data);
                    vehicles.add(currentVehicle);
                    vehicleCount++;
                } else if (line.startsWith("MAINTENANCE:") && currentVehicle != null) {
                    String data = line.substring(12);
                    MaintenanceRecord record = MaintenanceRecord.fromFileString(data);
                    currentVehicle.addMaintenance(record);
                    maintenanceCount++;
                }
            }

            if (vehicleCount > 0) {
                System.out.println("📂 Loaded " + vehicleCount + " vehicle(s) and " +
                        maintenanceCount + " maintenance record(s) from " + filename);
            }
        } catch (IOException e) {
            System.err.println("❌ Error loading data: " + e.getMessage());
        }
    }

    /**
     * Removes a vehicle from the system
     * @param vehicleId ID of the vehicle to remove
     * @return true if vehicle was removed, false otherwise
     */
    public boolean removeVehicle(String vehicleId) {
        boolean removed = vehicles.removeIf(v -> v.getVehicleId().equalsIgnoreCase(vehicleId));
        if (removed) {
            saveToFile(DATA_FILE);
        }
        return removed;
    }

    /**
     * Searches for vehicles by owner name
     * @param ownerName Owner name to search for (partial match)
     * @return List of matching vehicles
     */
    public List<Vehicle> searchByOwner(String ownerName) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getOwnerName().toLowerCase().contains(ownerName.toLowerCase())) {
                results.add(v);
            }
        }
        return results;
    }

    /**
     * Searches for vehicles by model
     * @param model Model name to search for (partial match)
     * @return List of matching vehicles
     */
    public List<Vehicle> searchByModel(String model) {
        List<Vehicle> results = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getModel().toLowerCase().contains(model.toLowerCase())) {
                results.add(v);
            }
        }
        return results;
    }
}