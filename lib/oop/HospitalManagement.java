// package lib.oop;
// import java.io.*;
// public class FileHandlingSimple {
//     public static void main(String[] args) {
//         try {
//             FileReader fr = new FileReader("input.txt");
//             FileWriter fw = new FileWriter("output.txt");
//             int ch;
//             String line = "";
//             while ((ch = fr.read()) != -1) {
//                 if (ch == '\n') {
//                     String[] parts = line.split(",");
//                     if (parts.length >= 5) {
//                         String customerName = parts[1];
//                         String coffeeSize = parts[3];
//                         String location = parts[4];
//                         // check first + last name
//                         String[] nameParts = customerName.split(" ");
//                         if (nameParts.length == 2 &&
//                                 nameParts[0].length() >= 3 &&
//                                 nameParts[1].length() >= 3 &&
//                                 (coffeeSize.equalsIgnoreCase("Large") || location.equalsIgnoreCase("DHA"))) {
//                             fw.write(line + "\n");
//                         }
//                     }
//                     line = "";
//                 } else {
//                     line += (char) ch;
//                 }
//             }
//             // process last line (if no newline at end)
//             if (!line.isEmpty()) {
//                 String[] parts = line.split(",");
//                 if (parts.length >= 5) {
//                     String customerName = parts[1];
//                     String coffeeSize = parts[3];
//                     String location = parts[4];

//                     String[] nameParts = customerName.split(" ");
//                     if (nameParts.length == 2 &&
//                             nameParts[0].length() >= 3 &&
//                             nameParts[1].length() >= 3 &&
//                             (coffeeSize.equalsIgnoreCase("Large") || location.equalsIgnoreCase("DHA"))) {

//                         fw.write(line + "\n");
//                     }
//                 }
//             }

//             fr.close();
//             fw.close();
//             System.out.println("Filtered data written to output.txt");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }

import java.io.*;
import java.util.*;

public class HospitalManagement {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient Data");
            System.out.println("2. View All Records");
            System.out.println("3. Search by Disease");
            System.out.println("4. Find Eldest Patient");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                // --- Add Patient Data ---
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Disease: ");
                String disease = sc.nextLine();
                System.out.print("Enter Treatment Cost (Visit 1): ");
                int c1 = sc.nextInt();
                System.out.print("Enter Treatment Cost (Visit 2): ");
                int c2 = sc.nextInt();
                System.out.print("Enter Treatment Cost (Visit 3): ");
                int c3 = sc.nextInt();

                // Write to file
                FileWriter fw = new FileWriter("patient.txt", true); // append mode
                fw.write(id + ", " + name + ", " + age + ", " + disease + ", " + c1 + ", " + c2 + ", " + c3 + "\n");
                fw.close();

                System.out.println("Patient added successfully!");

            } else if (choice == 2) {
                // --- View All Records ---
                FileReader fr = new FileReader("patient.txt");
                BufferedReader br = new BufferedReader(fr);
                String line;
                System.out.println("\n--- All Patient Records ---");
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
                br.close();
                fr.close();

            } else if (choice == 3) {
                // --- Search by Disease ---
                System.out.print("Enter disease name to search: ");
                String searchDisease = sc.nextLine();

                FileReader fr = new FileReader("patient.txt");
                BufferedReader br = new BufferedReader(fr);
                String line;
                boolean found = false;
                System.out.println("\n--- Patients with disease: " + searchDisease + " ---");
                while ((line = br.readLine()) != null) {
                    String[] data = line.split(", ");
                    if (data[3].equalsIgnoreCase(searchDisease)) {
                        System.out.println(line);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("No patient found with disease: " + searchDisease);
                }
                br.close();
                fr.close();

            } else if (choice == 4) {
                // --- Find Eldest Patient ---
                FileReader fr = new FileReader("patient.txt");
                BufferedReader br = new BufferedReader(fr);
                String line;
                String eldestPatient = "";
                int maxAge = -1;

                while ((line = br.readLine()) != null) {
                    String[] data = line.split(", ");
                    int age = Integer.parseInt(data[2]);
                    if (age > maxAge) {
                        maxAge = age;
                        eldestPatient = line;
                    }
                }
                br.close();
                fr.close();

                if (maxAge != -1) {
                    System.out.println("\nEldest Patient: " + eldestPatient);
                } else {
                    System.out.println("No records found.");
                }
            }
        } while (choice != 5);

        sc.close();
    }
}
