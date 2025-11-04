//import java.util.List;


import java.time.LocalDate;
import java.util.ArrayList;

public class Vehicle {
    private String vehicleId;
    private String model;
    private int year;
    private String ownerName;
    private String color;
    private ArrayList<MaintenanceRecord> maintenanceRecords;
    private LocalDate nextMaintenanceDate;

    // Constructor
    public Vehicle(String vehicleId, String model, int year, String ownerName, String color) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.year = year;
        this.ownerName = ownerName;
        this.color = color;
        this.maintenanceRecords = new ArrayList<>();
        this.nextMaintenanceDate = null;
    }

    // Getters
    public String getVehicleId() {
        return vehicleId;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public String getColor() {
        return color;
    }
    public LocalDate getNextMaintenanceDate() {
        return nextMaintenanceDate;
    }

    // Setters
    public void setNextMaintenanceDate(LocalDate date) {
        this.nextMaintenanceDate = date;
    }

    // Add maintenance
    public void addMaintenance(MaintenanceRecord record) {
        maintenanceRecords.add(record);
    }

    // Return maintenance records
    public ArrayList<MaintenanceRecord> getMaintenanceRecords() {
        return maintenanceRecords;
    }

    // Calculate total maintenance cost
    public double getTotalMaintenanceCost() {
        double total = 0;
        for (MaintenanceRecord r : maintenanceRecords) {
            total += r.getCost();
        }
        return total;
    }

    // Display format
    public String toString() {

        return "ID: " + vehicleId + " | Model: " + model + " (" + year + ") | Owner: " + ownerName +
                " | Color: " + color + " | Next Maintenance: " +
                (nextMaintenanceDate == null ? "Not set" : nextMaintenanceDate);
    }
}

//
//
//    import java.util.ArrayList;
//import java.util.List;
////represents vehicles and keeps its maingenace
//    public class Vehicle {
//
//        // --- Fields (the data we want to save for each car) ---
//        private String vehicleId;     // ID for the car
//        private String model;         // Model name
//        private int year;             // The year the car was prodced
//        private String ownerName;     // The owner's name
//        private String color;         // The car's color
//        private List<MaintenanceRecord> maintenanceRecords; // List of all maintenance for this car
//
//        //  Constructor
//        public Vehicle(String vehicleId, String model, int year, String ownerName, String color) {
//            this.vehicleId = vehicleId;
//            this.model = model;
//            this.year = year;
//            this.ownerName = ownerName;
//            this.color = color;
//            this.maintenanceRecords = new ArrayList<>();
//        }
//
//    //  Getters to allow other classes to read these values
//    public String getVehicleId() {
//        return vehicleId;
//        }
//    public String getModel() {
//            return model;
//        }
//    public int getYear() {
//            return year;
//        }
//    public String getOwnerName() {
//            return ownerName;
//        }
//    public String getColor() {
//            return color;
//        }
//    public List<MaintenanceRecord> getMaintenanceRecords() { return maintenanceRecords; }
//
//        // Method to add one maintenance record to this car
//        public void addMaintenance(MaintenanceRecord record) {
//            maintenanceRecords.add(record);
//        }
//
//        //  Method to calculate total cost of all maintenance
//        public double getTotalMaintenanceCost() {
//            double total = 0;
//            for (MaintenanceRecord record : maintenanceRecords) {
//                total += record.getCost();
//            }
//            return total;
//        }
//
//    @Override
//    public String toString() {
//        return "Vehicle{" +
//                "vehicleId='" + vehicleId + '\'' +
//                ", model='" + model + '\'' +
//                ", year=" + year +
//                ", ownerName='" + ownerName + '\'' +
//                ", color='" + color + '\'' +
//                ", maintenanceRecords=" + maintenanceRecords +
//                '}';
//    }
//
////    //  toString how this car will appear when printed
////        public String toString() {
////            return vehicleId + " | " + model + " (" + year + ") | Color: " + color +
////                    " | Owner: " + ownerName +
////                    " | Total Maintenance Cost: ₦" + String.format("%.2f", getTotalMaintenanceCost());
////        }
//    }
