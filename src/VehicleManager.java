//import java.io.*;
//import java.time.LocalDate;
//import java.util.*;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class VehicleManager {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    // Add vehicle
    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        System.out.println("✅ Vehicle added!");
    }

    // Find vehicle
    public Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles)
            if (v.getVehicleId().equalsIgnoreCase(id))
                return v;
        return null;
    }

    // Add maintenance
    public void addMaintenance(String id, MaintenanceRecord r) {
        Vehicle v = findVehicle(id);
        if (v != null) v.addMaintenance(r);
        else {
            System.out.println("⚠ Vehicle not found!");
        }
    }

    // View all vehicles
    public void viewAll() {
        if (vehicles.isEmpty()) System.out.println("No vehicles yet.");
        else for (Vehicle v : vehicles) System.out.println(v);
    }

    // View maintenance
    public void viewMaintenance(String id) {
        Vehicle v = findVehicle(id);
        for (MaintenanceRecord r : v.getMaintenanceRecords())
            System.out.println(r);
        System.out.println("Next maintenance: " +
                (v.getNextMaintenanceDate() == null ? "Not set" : v.getNextMaintenanceDate()));
        System.out.println("Total cost: ₦" + v.getTotalMaintenanceCost());

        if (v == null) {
            System.out.println("⚠ Vehicle not found!");
            return;
        }

    }

    // Save data
    public void save(String file) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(file));
            for (Vehicle v : vehicles) {
                w.write("VEHICLE," + v.getVehicleId() + "," + v.getModel() + "," + v.getYear() + "," +
                        v.getOwnerName() + "," + v.getColor() + "," +
                        (v.getNextMaintenanceDate() == null ? "null" : v.getNextMaintenanceDate()));
                w.newLine();
                for (MaintenanceRecord r : v.getMaintenanceRecords()) {
                    w.write("RECORD," + r.getDate() + "," + r.getDescription() + "," + r.getCost() + "," + r.getMechanicName());
                    w.newLine();
                }
            }
            w.close();
        } catch (Exception e) {
            System.out.println("⚠ Save error!");
        }
    }

    // Load data
    public void load(String file) {
        vehicles.clear();
        try {
            BufferedReader r = new BufferedReader(new FileReader(file));
//            v line store el
            String line;
//            h vehicle object
            Vehicle current = null;
            while ((line = r.readLine()) != null) {
                String[] p = line.split(",");
                if (p[0].equals("VEHICLE")) {
                    current = new Vehicle(p[1], p[2], Integer.parseInt(p[3]), p[4], p[5]);
                    if (!p[6].equals("null")) current.setNextMaintenanceDate(LocalDate.parse(p[6]));
                    vehicles.add(current);
                } else if (p[0].equals("RECORD") && current != null) {
                    current.addMaintenance(new MaintenanceRecord(LocalDate.parse(p[1]), p[2],
                            Double.parseDouble(p[3]), p[4]));
                }
            }
            r.close();
        } catch (Exception e) {
            System.out.println("⚠ No saved file yet.");
        }
    }

    // Search (model or owner)
    public void search(String keyword) {
        keyword = keyword.toLowerCase();
        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getModel().toLowerCase().contains(keyword) ||
                    v.getOwnerName().toLowerCase().contains(keyword)) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) System.out.println("No match found!");
    }

    // Set next maintenance
    public void setNext(String id, LocalDate date) {
        Vehicle v = findVehicle(id);
        if (v != null) {
            v.setNextMaintenanceDate(date);
            System.out.println("Next maintenance set!");
            save("vehicles.txt");
        } else System.out.println("Vehicle not found!");
    }

    // Report upcoming maintenance
    public void report() {
        LocalDate today = LocalDate.now();
        boolean due = false;
        for (Vehicle v : vehicles) {
            LocalDate d = v.getNextMaintenanceDate();
            if (d != null && !d.isAfter(today.plusDays(7))) {
                System.out.println(v.getModel() + " (" + v.getOwnerName() + ") due on " + d);
                due = true;
            }
        }
        if (!due) System.out.println("No vehicles need maintenance soon.");
    }

    // Export CSV
    public void exportCSV(String file) {
        try {
            BufferedWriter w = new BufferedWriter(new FileWriter(file));
            w.write("ID,Model,Year,Owner,Color,Date,Description,Cost,Mechanic,NextDate\n");
            for (Vehicle v : vehicles)
                for (MaintenanceRecord r : v.getMaintenanceRecords())
                    w.write(v.getVehicleId() + "," + v.getModel() + "," + v.getYear() + "," +
                            v.getOwnerName() + "," + v.getColor() + "," + r.getDate() + "," +
                            r.getDescription() + "," + r.getCost() + "," + r.getMechanicName() + "," +
                            (v.getNextMaintenanceDate() == null ? "Not set" : v.getNextMaintenanceDate()) + "\n");
            w.close();
            System.out.println("📤 Exported to " + file);
        } catch (Exception e) {
            System.out.println("⚠ Export error!");
        }
    }
}


//
//public class VehicleManager {
//
//    private ArrayList<Vehicle> vehicles = new ArrayList<>();
//
//    // Add a new vehicle
//    public void addVehicle(Vehicle v) {
//        vehicles.add(v);
//        System.out.println("Vehicle added!");
//    }
//
//    // Find vehicle by ID
//    public Vehicle findVehicle(String id) {
//        for (Vehicle v : vehicles) {
//            if (v.getVehicleId().equalsIgnoreCase(id))
//                return v;
//        }
//        return null;
//    }
//
//    // Add maintenance record
//    public void addMaintenance(String id, MaintenanceRecord r) {
//        Vehicle v = findVehicle(id);
//        if (v != null) {
//            v.addMaintenance(r);
//            System.out.println("Maintenance added!");
//        } else System.out.println("Vehicle not found!");
//    }
//
//    // View all vehicles
//    public void viewAll() {
//        if (vehicles.isEmpty()) System.out.println("No vehicles yet.");
//        else for (Vehicle v : vehicles) System.out.println(v);
//    }
//
//    // View maintenance of one vehicle
//    public void viewMaintenance(String id) {
//        Vehicle v = findVehicle(id);
//        if (v == null) {
//            System.out.println("Vehicle not found!");
//            return;
//        }
//        for (MaintenanceRecord r : v.getMaintenanceRecords())
//            System.out.println(r);
//        System.out.println("Next maintenance: " +
//                (v.getNextMaintenanceDate() == null ? "Not set" : v.getNextMaintenanceDate()));
//        System.out.println("Total cost: ₦" + v.getTotalMaintenanceCost());
//    }
//
//    // =====================
//    // SAVE AND LOAD FILE
//    // =====================
//    public void save(String file) {
//        try {
//            BufferedWriter w = new BufferedWriter(new FileWriter(file));
//            for (Vehicle v : vehicles) {
//                w.write("VEHICLE " + v.getVehicleId() + " " + v.getModel() + " " + v.getYear()
//                        + " " + v.getOwnerName() + " " + v.getColor() + " "
//                        + (v.getNextMaintenanceDate() == null ? "null" : v.getNextMaintenanceDate()));
//                w.newLine();
//                for (MaintenanceRecord r : v.getMaintenanceRecords()) {
//                    w.write("RECORD " + r.getDate() + " " + r.getDescription() + " " + r.getCost() + " " + r.getMechanicName());
//                    w.newLine();
//                }
//            }
//            w.close();
//        } catch (Exception e) {
//            System.out.println("Save error!");
//        }
//    }
//
//    public void load(String file) {
//        vehicles.clear();
//        try {
//            BufferedReader r = new BufferedReader(new FileReader(file));
//            String line;
//            Vehicle current = null;
//            while ((line = r.readLine()) != null) {
//                String[] p = line.split(" ");
//                if (p[0].equals("VEHICLE")) {
//                    current = new Vehicle(p[1], p[2], Integer.parseInt(p[3]), p[4], p[5]);
//                    if (!p[6].equals("null")) current.setNextMaintenanceDate(LocalDate.parse(p[6]));
//                    vehicles.add(current);
//                } else if (p[0].equals("RECORD") && current != null) {
//                    current.addMaintenance(new MaintenanceRecord(LocalDate.parse(p[1]), p[2],
//                            Double.parseDouble(p[3]), p[4]));
//                }
//            }
//            r.close();
//        } catch (Exception e) {
//            System.out.println("No file yet.");
//        }
//    }
//
//    // =====================
//    // FIXED SIMPLE FEATURES
//    // =====================
//
//    // 5. Search by model or owner
//    public void search(String keyword) {
//        keyword = keyword.toLowerCase();
//        boolean found = false;
//        for (Vehicle v : vehicles) {
//            if (v.getModel().toLowerCase().contains(keyword) ||
//                    v.getOwnerName().toLowerCase().contains(keyword)) {
//                System.out.println(v);
//                found = true;
//            }
//        }
//        if (!found) System.out.println("No match found!");
//    }
//
//    // 6. Set next maintenance date
//    public void setNext(String id, LocalDate date) {
//        Vehicle v = findVehicle(id);
//        if (v != null) {
//            v.setNextMaintenanceDate(date);
//            System.out.println("Next maintenance set!");
//            save("vehicles.txt");
//        } else System.out.println("Vehicle not found!");
//    }
//
//    // 7. Report for upcoming maintenance
//    public void report() {
//        LocalDate today = LocalDate.now();
//        boolean due = false;
//        for (Vehicle v : vehicles) {
//            LocalDate d = v.getNextMaintenanceDate();
//            if (d != null && !d.isAfter(today.plusDays(7))) {
//                System.out.println(v.getModel() + " due on " + d);
//                due = true;
//            }
//        }
//        if (!due) System.out.println("No vehicles need maintenance soon.");
//    }
//
//    // 8. Export maintenance to CSV file
//    public void exportCSV(String file) {
//        try {
//            BufferedWriter w = new BufferedWriter(new FileWriter(file));
//            w.write("ID,Model,Year,Owner,Color,Date,Description,Cost,Mechanic,NextDate\n");
//            for (Vehicle v : vehicles)
//                for (MaintenanceRecord r : v.getMaintenanceRecords())
//                    w.write(v.getVehicleId() + "," + v.getModel() + "," + v.getYear() + "," +
//                            v.getOwnerName() + "," + v.getColor() + "," + r.getDate() + "," +
//                            r.getDescription() + "," + r.getCost() + "," + r.getMechanicName() + "," +
//                            (v.getNextMaintenanceDate() == null ? "Not set" : v.getNextMaintenanceDate()) + "\n");
//            w.close();
//            System.out.println("Exported to " + file);
//        } catch (Exception e) {
//            System.out.println("Export error!");
//        }
//    }
//}