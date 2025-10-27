package package1.com;

import java.util.List;
import java.util.Scanner;

public class AlumniManagementSystem {
    private static AlumniDAO dao = new AlumniDAO();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Alumni Management System ===");
            System.out.println("1. Add Alumni");
            System.out.println("2. View All Alumni");
            System.out.println("3. Search Alumni by ID");
            System.out.println("4. Search Alumni by name");
            System.out.println("5. Update Alumni");
            System.out.println("6. Delete Alumni");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addAlumni(sc);
                    break;
                case 2:
                    viewAll();
                    break;
                case 3:
                    searchById(sc);
                    break;
                case 4:
                    searchByName(sc);
                    break;
                case 5:
                    updateAlumni(sc);
                    break;
                case 6:
                    deleteAlumni(sc);
                    break;
                case 7:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addAlumni(Scanner sc) {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();
            System.out.print("Enter Email: ");
            String email = sc.nextLine().trim();
            System.out.print("Enter Batch: ");
            String batch = sc.nextLine().trim();

            Alumni a = new Alumni(id, name, email, batch);
            if (dao.addAlumni(a)) System.out.println("Alumni added!");
            else System.out.println("Failed to add alumni.");
        } catch (NumberFormatException e) {
            System.out.println("ID must be a number.");
        }
    }

    private static void viewAll() {
        List<Alumni> list = dao.getAllAlumni();
        if (list.isEmpty()) {
            System.out.println("No alumni found!");
        } else {
            System.out.println("\n--- Alumni List ---");
            list.forEach(System.out::println);
        }
    }

    private static void searchById(Scanner sc) {
        System.out.print("Enter ID to search: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            Alumni a = dao.getAlumniById(id);
            System.out.println(a == null ? "No alumni found with ID " + id : a);
        } catch (NumberFormatException e) {
            System.out.println("ID must be a number.");
        }
    }

    private static void searchByName(Scanner sc) {
        System.out.print("Enter name or part of name: ");
        String name = sc.nextLine().trim();
        List<Alumni> results = dao.searchByName(name);
        if (results.isEmpty()) System.out.println("No alumni found.");
        else results.forEach(System.out::println);
    }

    private static void updateAlumni(Scanner sc) {
        try {
            System.out.print("Enter ID to update: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            Alumni existing = dao.getAlumniById(id);
            if (existing == null) {
                System.out.println("No alumni found with ID " + id);
                return;
            }
            System.out.print("Enter new Name (blank to keep): ");
            String name = sc.nextLine().trim();
            System.out.print("Enter new Email (blank to keep): ");
            String email = sc.nextLine().trim();
            System.out.print("Enter new Batch (blank to keep): ");
            String batch = sc.nextLine().trim();

            if (name.isEmpty()) name = existing.getName();
            if (email.isEmpty()) email = existing.getEmail();
            if (batch.isEmpty()) batch = existing.getBatch();

            Alumni a = new Alumni(id, name, email, batch);
            if (dao.updateAlumni(a)) System.out.println("Updated successfully.");
            else System.out.println("Update failed.");
        } catch (NumberFormatException e) {
            System.out.println("ID must be a number.");
        }
    }

    private static void deleteAlumni(Scanner sc) {
        System.out.print("Enter ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Are you sure? (y/n): ");
            String conf = sc.nextLine().trim();
            if (conf.equalsIgnoreCase("y")) {
                if (dao.deleteAlumni(id)) System.out.println("Deleted.");
                else System.out.println("Delete failed or ID not found.");
            } else {
                System.out.println("Delete canceled.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID must be a number.");
        }
    }
}
