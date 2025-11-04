//import java.time.LocalDate;
//import java.util.Scanner;
//


import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        VehicleManager manager = new VehicleManager();

        manager.load("vehicles.txt");

        while (true) {
            System.out.println("\n=== VEHICLE MENU ===");
            System.out.println("1. Register Vehicle");
            System.out.println("2. Add Maintenance");
            System.out.println("3. View All Vehicles");
            System.out.println("4. View Vehicle Maintenance");
            System.out.println("5. Search (Model or Owner)");
            System.out.println("6. Set Next Maintenance Date");
            System.out.println("7. Generate Maintenance Report");
            System.out.println("8. Export to CSV");
            System.out.println("9. Exit");
            System.out.print("Choice: ");
            String choice = in.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("ID: "); String id = in.nextLine();
                    System.out.print("Model: "); String model = in.nextLine();
                    System.out.print("Year: "); int year = Integer.parseInt(in.nextLine());
                    System.out.print("Owner: "); String owner = in.nextLine();
                    System.out.print("Color: "); String color = in.nextLine();
                    manager.addVehicle(new Vehicle(id, model, year, owner, color));
                    manager.save("vehicles.txt");
                    break;

                case "2":
                    System.out.print("Vehicle ID: "); String vid = in.nextLine();
                    System.out.print("Date (YYYY-MM-DD): "); LocalDate date = LocalDate.parse(in.nextLine());
                    System.out.print("Description: "); String desc = in.nextLine();
                    System.out.print("Cost: "); double cost = Double.parseDouble(in.nextLine());
                    System.out.print("Mechanic: "); String mech = in.nextLine();
                    manager.addMaintenance(vid, new MaintenanceRecord(date, desc, cost, mech));
                    manager.save("vehicles.txt");
                    break;

                case "3": manager.viewAll(); break;
                case "4":
                    System.out.print("Vehicle ID: ");
                    manager.viewMaintenance(in.nextLine());
                    break;
                case "5":
                    System.out.print("Search (model or owner): ");
                    manager.search(in.nextLine());
                    break;
                case "6":
                    System.out.print("Vehicle ID: "); String nid = in.nextLine();
                    System.out.print("Next date (YYYY-MM-DD): "); LocalDate nd = LocalDate.parse(in.nextLine());
                    manager.setNext(nid, nd);
                    break;
                case "7": manager.report(); break;
                case "8":
                    manager.exportCSV("maintenance.csv");
                    System.out.println("Check folder for maintenance.csv");
                    break;
                case "9":
                    manager.save("vehicles.txt");
                    System.out.println("Saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
