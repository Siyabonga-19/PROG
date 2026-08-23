import java.util.Scanner;

public class Main {
    private static final WardManager manager = new WardManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n=========================================");
            System.out.println("  MEDICARE HOSPITAL PATIENT ADMISSION ");
            System.out.println("=========================================");
            System.out.println("1. Patient Management");
            System.out.println("2. Bed Management");
            System.out.println("3. Reports");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": patientMenu(); break;
                case "2": bedMenu(); break;
                case "3": reportMenu(); break;
                case "4": exit = true; System.out.println("Exiting System. Goodbye!"); break;
                default: System.out.println("Invalid selection. Try again.");
            }
        }
        scanner.close();
    }

    private static void patientMenu() {
        System.out.println("\n--- Patient Management ---");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.print("Option: ");
        String opt = scanner.nextLine();

        switch (opt) {
            case "1":
                System.out.print("Enter Patient ID: ");
                String id = scanner.nextLine();
                System.out.print("First Name: ");
                String fn = scanner.nextLine();
                System.out.print("Last Name: ");
                String ln = scanner.nextLine();
                System.out.print("Age: ");
                int age = Integer.parseInt(scanner.nextLine());
                System.out.print("Gender: ");
                String gender = scanner.nextLine();
                System.out.print("Medical Condition: ");
                String cond = scanner.nextLine();
                System.out.println("Category (1-Inpatient, 2-Outpatient, 3-Emergency): ");
                int catChoice = Integer.parseInt(scanner.nextLine());

                Patient p;
                if (catChoice == 1) {
                    p = new Inpatient(id, fn, ln, age, gender, cond, null, null);
                } else if (catChoice == 2) {
                    p = new Patient(id, fn, ln, age, gender, cond, PatientCategory.OUTPATIENT);
                } else {
                    p = new Patient(id, fn, ln, age, gender, cond, PatientCategory.EMERGENCY);
                }

                if (manager.registerPatient(p)) {
                    System.out.println("Patient registered successfully.");
                } else {
                    System.out.println("Error: Duplicate Patient ID.");
                }
                break;

            case "2":
                System.out.print("Enter Patient ID to search: ");
                Patient found = manager.findPatientById(scanner.nextLine());
                if (found != null) {
                    System.out.println(found.displayDetails());
                } else {
                    System.out.println("Patient not found.");
                }
                break;

            case "3":
                System.out.print("Enter Patient ID to update: ");
                String uid = scanner.nextLine();
                System.out.print("New First Name: "); String ufn = scanner.nextLine();
                System.out.print("New Last Name: "); String uln = scanner.nextLine();
                System.out.print("New Age: "); int uage = Integer.parseInt(scanner.nextLine());
                System.out.print("New Gender: "); String ug = scanner.nextLine();
                System.out.print("New Condition: "); String uc = scanner.nextLine();

                if (manager.updatePatient(uid, ufn, uln, uage, ug, uc)) {
                    System.out.println("Patient updated successfully.");
                } else {
                    System.out.println("Patient not found.");
                }
                break;

            case "4":
                System.out.print("Enter Patient ID to delete: ");
                if (manager.deletePatient(scanner.nextLine())) {
                    System.out.println("Patient deleted.");
                } else {
                    System.out.println("Patient not found.");
                }
                break;
        }
    }

    private static void bedMenu() {
        System.out.println("\n--- Bed Management ---");
        System.out.println("1. Allocate Bed");
        System.out.println("2. Release Bed");
        System.out.println("3. View Ward Layout");
        System.out.println("4. View Available Beds");
        System.out.println("5. View Occupied Beds");
        System.out.print("Option: ");
        String opt = scanner.nextLine();

        switch (opt) {
            case "1":
                if (manager.getAvailableBeds().isEmpty()) {
                    System.out.println("Allocation Failed: No available beds in the ward.");
                    return;
                }
                System.out.print("Enter Inpatient ID: ");
                String pid = scanner.nextLine();
                System.out.print("Enter Bed Code (e.g., B01): ");
                String bedCode = scanner.nextLine();

                if (manager.allocateBed(pid, bedCode)) {
                    System.out.println("Bed allocated successfully.");
                } else {
                    System.out.println("Allocation failed. Ensure patient is an Inpatient and bed is available.");
                }
                break;

            case "2":
                System.out.print("Enter Bed Code to release (e.g., B01): ");
                if (manager.releaseBed(scanner.nextLine())) {
                    System.out.println("Bed released successfully.");
                } else {
                    System.out.println("Failed to release bed. Bed may already be vacant.");
                }
                break;

            case "3":
                manager.displayWardLayout();
                break;

            case "4":
                System.out.println("Available Beds: " + manager.getAvailableBeds());
                break;

            case "5":
                System.out.println("Occupied Beds: " + manager.getOccupiedBeds());
                break;
        }
    }

    private static void reportMenu() {
        System.out.println("\n--- Ward Reports ---");
        System.out.println("1. Display All Registered Patients (Sorted)");
        System.out.println("2. Ward Occupancy Summary");
        System.out.print("Option: ");
        String opt = scanner.nextLine();

        if (opt.equals("1")) {
            System.out.println("Sort by: 1. Surname | 2. Patient ID");
            String sortOpt = scanner.nextLine();
            if (sortOpt.equals("1")) manager.sortPatientsByLastName();
            else manager.sortPatientsById();

            System.out.println("\n--- Registered Patients List ---");
            for (Patient p : manager.getPatients()) {
                System.out.println(p.displayDetails());
            }
        } else if (opt.equals("2")) {
            System.out.println("Total Registered Patients: " + manager.getPatients().size());
            System.out.println("Total Occupied Beds: " + manager.getOccupiedBeds().size());
            System.out.println("Available Beds Count: " + manager.getAvailableBeds().size());
            System.out.printf("Ward Occupancy Rate: %.2f%%\n", manager.getOccupancyPercentage());
        }
    }
}
