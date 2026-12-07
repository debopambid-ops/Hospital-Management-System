package hospital.view;

import hospital.controller.HospitalController;
import hospital.exceptions.DuplicateRecordException;
import hospital.exceptions.RecordNotFoundException;
import hospital.model.Doctor;
import hospital.model.Patient;

import java.util.Scanner;

/** Handles all console input and output. */
public class ConsoleView {

    private final HospitalController controller;
    private final Scanner sc = new Scanner(System.in);

    public ConsoleView(HospitalController controller) {
        this.controller = controller;
    }

    public void start() {
        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Add Doctor");
            System.out.println("7. View Doctors");
            System.out.println("8. Search Doctor");
            System.out.println("9. Update Doctor");
            System.out.println("10. Delete Doctor");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            try {
                switch (choice) {
                    case 1 -> addPatient();
                    case 2 -> viewPatients();
                    case 3 -> searchPatient();
                    case 4 -> updatePatient();
                    case 5 -> deletePatient();
                    case 6 -> addDoctor();
                    case 7 -> viewDoctors();
                    case 8 -> searchDoctor();
                    case 9 -> updateDoctor();
                    case 10 -> deleteDoctor();
                    case 0 -> System.out.println("Exiting system...");
                    default -> System.out.println("Invalid choice.");
                }
            } catch (DuplicateRecordException | RecordNotFoundException |
                     IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);
    }

    private void addPatient() {
        System.out.println("\n--- Add Patient ---");

        System.out.print("Enter ID: ");
        int id = readInt();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = readInt();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter ailment: ");
        String ailment = sc.nextLine();

        System.out.print("Enter blood group: ");
        String bloodGroup = sc.nextLine();

        controller.addPatient(
            new Patient(id, name, age, phone, ailment, bloodGroup)
        );

        System.out.println("Patient added successfully.");
    }

    private void viewPatients() {
        System.out.println("\n--- Patient List ---");

        if (controller.getPatients().isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        controller.getPatients().forEach(
            p -> System.out.println(p.summary())
        );
    }

    private void searchPatient() {
        System.out.print("Enter patient ID: ");
        int id = readInt();

        System.out.println(controller.getPatient(id).summary());
    }

    private void updatePatient() {
        System.out.print("Enter patient ID to update: ");
        int id = readInt();

        Patient old = controller.getPatient(id);

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new age: ");
        int age = readInt();

        System.out.print("Enter new phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter new ailment: ");
        String ailment = sc.nextLine();

        System.out.print("Enter new blood group: ");
        String bloodGroup = sc.nextLine();

        Patient updated = new Patient(
            id, name, age, phone, ailment, bloodGroup
        );

        controller.updatePatient(id, updated);
        System.out.println("Patient updated successfully.");
    }

    private void deletePatient() {
        System.out.print("Enter patient ID to delete: ");
        int id = readInt();

        controller.deletePatient(id);
        System.out.println("Patient deleted successfully.");
    }

    private void addDoctor() {
        System.out.println("\n--- Add Doctor ---");

        System.out.print("Enter ID: ");
        int id = readInt();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = readInt();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter room number: ");
        String room = sc.nextLine();

        controller.addDoctor(
            new Doctor(id, name, age, phone, specialization, room)
        );

        System.out.println("Doctor added successfully.");
    }

    private void viewDoctors() {
        System.out.println("\n--- Doctor List ---");

        if (controller.getDoctors().isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }

        controller.getDoctors().forEach(
            d -> System.out.println(d.summary())
        );
    }

    private void searchDoctor() {
        System.out.print("Enter doctor ID: ");
        int id = readInt();

        System.out.println(controller.getDoctor(id).summary());
    }

    private void updateDoctor() {
        System.out.print("Enter doctor ID to update: ");
        int id = readInt();

        controller.getDoctor(id);

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new age: ");
        int age = readInt();

        System.out.print("Enter new phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter new specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter new room number: ");
        String room = sc.nextLine();

        Doctor updated = new Doctor(
            id, name, age, phone, specialization, room
        );

        controller.updateDoctor(id, updated);
        System.out.println("Doctor updated successfully.");
    }

    private void deleteDoctor() {
        System.out.print("Enter doctor ID to delete: ");
        int id = readInt();

        controller.deleteDoctor(id);
        System.out.println("Doctor deleted successfully.");
    }

    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}