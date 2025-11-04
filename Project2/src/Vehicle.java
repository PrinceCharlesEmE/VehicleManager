import java.util.ArrayList;
import java.util.List;

public class Vehicle {
    // Static counter for auto-generating vehicle IDs
    private static int idCounter = 1;

    // Instance variables (attributes)
    private String vehicleId;
    private String model;
    private int year;
    private String ownerName;
    private List<MaintenanceRecord> maintenanceRecords;

    /**
     * Constructor for creating a new vehicle (auto-generates ID)
     * @param model Vehicle model name
     * @param year Year of manufacture
     * @param ownerName Name of the vehicle owner
     */
    public Vehicle(String model, int year, String ownerName) {
        this.vehicleId = "VEH" + String.format("%04d", idCounter++);
        this.model = model;
        this.year = year;
        this.ownerName = ownerName;
        this.maintenanceRecords = new ArrayList<>();
    }

    /**
     * Constructor for loading vehicle from file (with existing ID)
     * @param vehicleId Existing vehicle ID
     * @param model Vehicle model name
     * @param year Year of manufacture
     * @param ownerName Name of the vehicle owner
     */
    public Vehicle(String vehicleId, String model, int year, String ownerName) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.year = year;
        this.ownerName = ownerName;
        this.maintenanceRecords = new ArrayList<>();
        updateIdCounter(vehicleId);
    }

    /**
     * Updates the static ID counter when loading from file
     * Ensures new IDs don't conflict with existing ones
     */
    private static void updateIdCounter(String vehicleId) {
        try {
            int id = Integer.parseInt(vehicleId.substring(3));
            if (id >= idCounter) {
                idCounter = id + 1;
            }
        } catch (Exception e) {
            // If parsing fails, just continue
        }
    }

    /**
     * Adds a maintenance record to this vehicle
     * @param record The maintenance record to add
     */
    public void addMaintenance(MaintenanceRecord record) {
        maintenanceRecords.add(record);
    }

    /**
     * Calculates total maintenance cost for this vehicle
     * @return Total cost of all maintenance records
     */
    public double getTotalMaintenanceCost() {
        return maintenanceRecords.stream()
                .mapToDouble(MaintenanceRecord::getCost)
                .sum();
    }

    /**
     * Gets a copy of the maintenance records list
     * @return List of maintenance records (defensive copy)
     */
    public List<MaintenanceRecord> getMaintenanceRecords() {
        return new ArrayList<>(maintenanceRecords);
    }

    // Getters
    public String getVehicleId() { return vehicleId; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getOwnerName() { return ownerName; }

    /**
     * Converts vehicle data to file format string
     * @return String representation for file storage
     */
    public String toFileString() {
        return vehicleId + "|" + model + "|" + year + "|" + ownerName;
    }

    /**
     * Creates a Vehicle object from file format string
     * @param line Line from file containing vehicle data
     * @return Vehicle object
     */
    public static Vehicle fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Vehicle(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
    }

    /**
     * String representation of vehicle for display
     * @return Formatted string with vehicle details
     */
    @Override
    public String toString() {
        return String.format("%s | %s (%d) | Owner: %s | Records: %d | Total Cost: ₦%.2f",
                vehicleId, model, year, ownerName, maintenanceRecords.size(), getTotalMaintenanceCost());
    }
}