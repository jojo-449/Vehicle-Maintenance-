//import java.time.LocalDate;
//

import java.time.LocalDate;

public class MaintenanceRecord {
    private LocalDate date;
    private String description;
    private double cost;
    private String mechanicName;

    // Constructor
    public MaintenanceRecord(LocalDate date, String description, double cost, String mechanicName) {
        this.date = date;
        this.description = description;
        this.cost = cost;
        this.mechanicName = mechanicName;
    }

    // Getters
    public LocalDate getDate() {
        return date;
    }
    public String getDescription() {
        return description;
    }
    public double getCost() {
        return cost;
    }
    public String getMechanicName() {
        return mechanicName;
    }

    // Display format
    public String toString() {
        return date + " | " + description + " | ₦" + cost + " | Mechanic: " + mechanicName;
    }
}



////
//// Used to store one maintenance record for a vehicle.
//// Each record has a date, what was done, how much it cost, and who did it.
//public class MaintenanceRecord {
//
//    //  Fields (the data this class stores)
//    private LocalDate date;        // The date when the maintenance happened
//    private String description;    // What was done
//    private double cost;           // How much it cost
//    private String mechanicName;   // Name of the mechanic that did it
//
//
//    public MaintenanceRecord(LocalDate date, String description, double cost, String mechanicName) {
//        this.date = date;
//        this.description = description;
//        this.cost = cost;
//        this.mechanicName = mechanicName;
//    }
//
//    public LocalDate getDate() {
//        return date;
//    }
//    public String getDescription() {
//        return description;
//    }
//    public double getCost() {
//        return cost;
//    }
//    public String getMechanicName() {
//        return mechanicName;
//    }
//
//    @Override
//    public String toString() {
//        return "MaintenanceRecord{" +
//                "date=" + date +
//                ", description='" + description + '\'' +
//                ", cost=" + cost +
//                ", mechanicName='" + mechanicName + '\'' +
//                '}';
//    }
//
////    public String toString() {
////        return date + " | " + description + " | ₦" + String.format("%.2f", cost) +
////                " | Mechanic: " + mechanicName;
////    }
//}