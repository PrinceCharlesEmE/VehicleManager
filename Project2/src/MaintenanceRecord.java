import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single maintenance record for a vehicle
 * @author Your Name
 * @course Object-Oriented Programming
 * @instructor Mr Idris Adejumo
 */
public class MaintenanceRecord {
    // Instance variables (attributes)
    private LocalDate date;
    private String description;
    private double cost;
    private String mechanicName;

    /**
     * Constructor to create a maintenance record
     * @param date Date of maintenance
     * @param description Description of maintenance work
     * @param cost Cost of maintenance
     * @param mechanicName Name of the mechanic who performed the work
     */
    public MaintenanceRecord(LocalDate date, String description, double cost, String mechanicName) {
        this.date = date;
        this.description = description;
        this.cost = cost;
        this.mechanicName = mechanicName;
    }

    // Getters
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }
    public double getCost() { return cost; }
    public String getMechanicName() { return mechanicName; }

    /**
     * Converts maintenance record to file format string
     * @return String representation for file storage
     */
    public String toFileString() {
        return date.toString() + "|" + description + "|" + cost + "|" + mechanicName;
    }

    /**
     * Creates a MaintenanceRecord object from file format string
     * @param line Line from file containing maintenance data
     * @return MaintenanceRecord object
     */
    public static MaintenanceRecord fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new MaintenanceRecord(
                LocalDate.parse(parts[0]),
                parts[1],
                Double.parseDouble(parts[2]),
                parts[3]
        );
    }

    /**
     * String representation of maintenance record for display
     * @return Formatted string with record details
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("[%s] %s | Cost: ₦%.2f | Mechanic: %s",
                date.format(formatter), description, cost, mechanicName);
    }
}
