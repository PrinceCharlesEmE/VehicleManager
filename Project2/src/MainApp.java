import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Main application class - handles user interface and menu system
 * @author Your Name
 * @course Object-Oriented Programming
 * @instructor Mr Idris Adejumo
 */
public class MainApp {
    // Instance variables
    private VehicleManager manager;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;

    /**
     * Constructor - initializes the application
     */
    public MainApp() {
        this.manager = new VehicleManager();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }

    /**
     * Main application loop
     */
    public void run() {
        printHeader();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = getIntInput("👉 Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1 -> registerNewVehicle();
                case 2 -> viewAllVehicles();
                case 3 -> addMaintenanceRecord();
                case 4 -> viewMaintenanceHistory();
                case 5 -> viewMaintenanceCostSummary();
                case 6 -> searchVehicles();
                case 7 -> removeVehicle();
                case 8 -> {
                    System.out.println("\n💾 Saving data...");
                    manager.saveToFile("vehicles.txt");
                    System.out.println("✅ Thank you for using Vehicle Maintenance Tracker!");
                    System.out.println("👋 Goodbye!\n");
                    running = false;
                }
                default -> System.out.println("❌ Invalid choice. Please select 1-8.");
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    /**
     * Displays the application header
     */
    private void printHeader() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("║" + " ".repeat(78) + "║");
        System.out.println("║" + " ".repeat(20) + " VEHICLE MAINTENANCE TRACKER SYSTEM " + " ".repeat(19) + "║");
        System.out.println("║" + " ".repeat(21) + "Maker: Prince Charles Emelogu"+"".repeat(182) +"║");
        System.out.println("║" + " ".repeat(25) + "Object-Oriented Programming Project" + " ".repeat(18) + "║");
        System.out.println("║" + " ".repeat(28) + "Instructor: Mr Idris" + " ".repeat(22) + "║");
        System.out.println("║" + " ".repeat(78) + "║");
        System.out.println("═".repeat(80) + "\n");
    }

    /**
     * Displays the main menu
     */
    private void showMenu() {
        System.out.println("\n" + "╔" + "═".repeat(78) + "╗");
        System.out.println("║" + " ".repeat(32) + "MAIN MENU" + " ".repeat(37) + "║");
        System.out.println("╠" + "═".repeat(78) + "╣");
        System.out.println("║  1. Register New Vehicle" + " ".repeat(52) + "║");
        System.out.println("║  2. View All Vehicles" + " ".repeat(55) + "║");
        System.out.println("║  3. Add Maintenance Record" + " ".repeat(50) + "║");
        System.out.println("║  4. View Maintenance History" + " ".repeat(48) + "║");
        System.out.println("║  5. View Maintenance Cost Summary" + " ".repeat(43) + "║");
        System.out.println("║  6. Search Vehicles (by Owner/Model)" + " ".repeat(40) + "║");
        System.out.println("║  7. Remove Vehicle" + " ".repeat(58) + "║");
        System.out.println("║  8. Save & Exit" + " ".repeat(61) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝");
    }

    /**
     * Handles vehicle registration
     */
    private void registerNewVehicle() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║  REGISTER NEW VEHICLE" + " ".repeat(55) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        String model = getStringInput("🚗 Vehicle Model (e.g., Toyota Camry): ");
        int year = getIntInput("📅 Year of Manufacture: ");
        String ownerName = getStringInput("👤 Owner Name: ");

        Vehicle vehicle = new Vehicle(model, year, ownerName);
        manager.addVehicle(vehicle);

        System.out.println("\n✅ Vehicle registered successfully!");
        System.out.println("📋 Vehicle ID: " + vehicle.getVehicleId());
        System.out.println("   Model: " + vehicle.getModel());
        System.out.println("   Year: " + vehicle.getYear());
        System.out.println("   Owner: " + vehicle.getOwnerName());
    }

    /**
     * Displays all vehicles
     */
    private void viewAllVehicles() {
        manager.viewAllVehicles();
    }

    /**
     * Handles adding maintenance record
     */
    private void addMaintenanceRecord() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║  ADD MAINTENANCE RECORD" + " ".repeat(53) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        String vehicleId = getStringInput("🆔 Vehicle ID: ");
        Optional<Vehicle> vehicleOpt = manager.findVehicle(vehicleId);

        if (vehicleOpt.isEmpty()) {
            System.out.println("❌ Vehicle not found! Please check the ID.");
            return;
        }

        Vehicle vehicle = vehicleOpt.get();
        System.out.println("✅ Vehicle found: " + vehicle.getModel() + " (Owner: " + vehicle.getOwnerName() + ")\n");

        LocalDate date = getDateInput("📅 Maintenance Date (dd/MM/yyyy): ");
        String description = getStringInput("📝 Description (e.g., Oil change): ");
        double cost = getDoubleInput("💰 Cost (₦): ");
        String mechanicName = getStringInput("🔧 Mechanic Name: ");

        MaintenanceRecord record = new MaintenanceRecord(date, description, cost, mechanicName);
        manager.addMaintenanceToVehicle(vehicleId, record);

        System.out.println("\n✅ Maintenance record added successfully!");
    }

    /**
     * Displays maintenance history for a vehicle
     */
    private void viewMaintenanceHistory() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║  VIEW MAINTENANCE HISTORY" + " ".repeat(51) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        String vehicleId = getStringInput("🆔 Vehicle ID: ");
        manager.viewVehicleMaintenance(vehicleId);
    }

    /**
     * Displays maintenance cost summary for all vehicles
     */
    private void viewMaintenanceCostSummary() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║  MAINTENANCE COST SUMMARY" + " ".repeat(51) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        List<Vehicle> vehicles = manager.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles registered.");
            return;
        }

        System.out.println("Vehicle ID | Model | Owner | Total Cost");
        System.out.println("-".repeat(80));

        double grandTotal = 0.0;
        for (Vehicle v : vehicles) {
            double cost = v.getTotalMaintenanceCost();
            grandTotal += cost;
            System.out.printf("%s | %s (%d) | %s | ₦%.2f%n",
                    v.getVehicleId(), v.getModel(), v.getYear(), v.getOwnerName(), cost);
        }

        System.out.println("-".repeat(80));
        System.out.printf("GRAND TOTAL: ₦%.2f%n", grandTotal);
    }

    /**
     * Handles vehicle search by owner or model
     */
    private void searchVehicles() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║  SEARCH VEHICLES" + " ".repeat(60) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        System.out.println("Search by:");
        System.out.println("1. Owner Name");
        System.out.println("2. Model");

        int choice = getIntInput("Choose: ");
        List<Vehicle> results = new ArrayList<>();

        if (choice == 1) {
            String owner = getStringInput("Enter owner name: ");
            results = manager.searchByOwner(owner);
        } else if (choice == 2) {
            String model = getStringInput("Enter model: ");
            results = manager.searchByModel(model);
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        if (results.isEmpty()) {
            System.out.println("❌ No vehicles found.");
        } else {
            System.out.println("\n✅ Found " + results.size() + " vehicle(s):");
            System.out.println("-".repeat(80));
            for (Vehicle v : results) {
                System.out.println(v);
            }
        }
    }

    /**
     * Handles vehicle removal
     */
    private void removeVehicle() {
        System.out.println("╔" + "═".repeat(78) + "╗");
        System.out.println("║  REMOVE VEHICLE" + " ".repeat(61) + "║");
        System.out.println("╚" + "═".repeat(78) + "╝\n");

        String vehicleId = getStringInput("🆔 Vehicle ID: ");
        String confirm = getStringInput("⚠️  Are you sure? This cannot be undone (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            if (manager.removeVehicle(vehicleId)) {
                System.out.println("✅ Vehicle removed successfully!");
            } else {
                System.out.println("❌ Vehicle not found!");
            }
        } else {
            System.out.println("❌ Removal cancelled.");
        }
    }

    // Input Helper Methods with validation and error handling

    /**
     * Gets string input from user
     */
    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Gets integer input with validation
     */
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Gets double input with validation
     */
    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    /**
     * Gets date input with validation
     */
    private LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String dateStr = scanner.nextLine().trim();
                return LocalDate.parse(dateStr, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Invalid date format. Use dd/MM/yyyy (e.g., 24/10/2024)");
            }
        }
    }

    /**
     * Main entry point of the application
     */
    public static void main(String[] args) {
        MainApp app = new MainApp();
        app.run();
    }
}