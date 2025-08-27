package lib.oop;

import java.sql.*;
import java.util.Scanner;

// ---------------- DATABASE CONNECTION ----------------
class DBConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=HospitalDB;encrypt=false";
    private static final String USER = "DbUser"; // your SQL login
    private static final String PASSWORD = "Admin@123";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

// ---------------- PERSON & PATIENT CLASSES ----------------
abstract class Person {
    protected String name;
    protected int age;
    protected String gender;

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public abstract void displayInfo();
}

class Patient extends Person {
    private int patientID;
    private String disease;
    private String patientType;

    public Patient(String name, int age, String gender, String disease, String patientType) {
        super(name, age, gender);
        this.disease = disease;
        this.patientType = patientType;
    }

    public void setPatientID(int id) {
        this.patientID = id;
    }

    public int getPatientID() {
        return patientID;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Disease: " + disease);
        System.out.println("Type: " + patientType);
    }

    public String getDisease() {
        return disease;
    }

    public String getPatientType() {
        return patientType;
    }
}

// ---------------- DOCTOR CLASS ----------------
class Doctor {
    private int doctorID;
    private String name;
    private String specialization;

    public Doctor(int doctorID, String name, String specialization) {
        this.doctorID = doctorID;
        this.name = name;
        this.specialization = specialization;
    }

    public void displayInfo() {
        System.out.println("Doctor ID: " + doctorID);
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
    }

    public int getDoctorID() {
        return doctorID;
    }

    public String getName() {
        return name;
    }
}

// ---------------- HOSPITAL MANAGEMENT SYSTEM ----------------
public class HospitalManagementSystem {
    private Connection conn;

    public HospitalManagementSystem() {
        conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Connected to SQL Server successfully!");
            createTables();
        } else {
            System.out.println("❌ Database connection failed!");
        }
    }

    // ---------------- CREATE TABLES ----------------
    private void createTables() {
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("IF OBJECT_ID('Person','U') IS NULL " +
                    "CREATE TABLE Person (PersonID INT PRIMARY KEY IDENTITY, Name NVARCHAR(100), Age INT, Gender NVARCHAR(10))");

            stmt.executeUpdate("IF OBJECT_ID('Patient','U') IS NULL " +
                    "CREATE TABLE Patient (PatientID INT PRIMARY KEY IDENTITY, PersonID INT FOREIGN KEY REFERENCES Person(PersonID), Disease NVARCHAR(100), PatientType NVARCHAR(20))");

            stmt.executeUpdate("IF OBJECT_ID('Doctor','U') IS NULL " +
                    "CREATE TABLE Doctor (DoctorID INT PRIMARY KEY IDENTITY, Name NVARCHAR(100), Specialization NVARCHAR(50))");

            stmt.executeUpdate("IF OBJECT_ID('Appointment','U') IS NULL " +
                    "CREATE TABLE Appointment (AppointmentID INT PRIMARY KEY IDENTITY, PatientID INT FOREIGN KEY REFERENCES Patient(PatientID), DoctorID INT FOREIGN KEY REFERENCES Doctor(DoctorID), AppointmentDate DATETIME)");

            System.out.println("✅ Tables are ready!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- MENU SYSTEM ----------------
    public void runMenu() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== Hospital Patient Tracking System ===");
            System.out.println("1. Person CRUD");
            System.out.println("2. Add Patient");
            System.out.println("3. View Patients");
            System.out.println("4. Add Doctor");
            System.out.println("5. View Doctors");
            System.out.println("6. Schedule Appointment");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    personMenu(sc);
                    break;
                case 2:
                    addPatient(sc);
                    break;
                case 3:
                    viewPatients();
                    break;
                case 4:
                    addDoctor(sc);
                    break;
                case 5:
                    viewDoctors();
                    break;
                case 6:
                    scheduleAppointment(sc);
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }

    // ---------------- PERSON CRUD MENU ----------------
    private void personMenu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- Person CRUD Menu ---");
            System.out.println("1. Add Person");
            System.out.println("2. View Persons");
            System.out.println("3. Update Person");
            System.out.println("4. Delete Person");
            System.out.println("5. Go Back");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPerson(sc);
                    break;
                case 2:
                    viewPersons();
                    break;
                case 3:
                    updatePerson(sc);
                    break;
                case 4:
                    deletePerson(sc);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // ---------------- PERSON CRUD METHODS ----------------
    private void addPerson(Scanner sc) {
        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement("INSERT INTO Person(Name,Age,Gender) VALUES(?,?,?)");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.executeUpdate();
            System.out.println("✅ Person added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void viewPersons() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Person");
            System.out.println("\n--- Persons List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("PersonID") +
                        ", Name: " + rs.getString("Name") +
                        ", Age: " + rs.getInt("Age") +
                        ", Gender: " + rs.getString("Gender"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updatePerson(Scanner sc) {
        try {
            System.out.print("Enter Person ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();
            System.out.print("Enter New Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter New Gender: ");
            String gender = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement("UPDATE Person SET Name=?, Age=?, Gender=? WHERE PersonID=?");
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Person updated successfully!");
            else
                System.out.println("❌ Person ID not found!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void deletePerson(Scanner sc) {
        try {
            System.out.print("Enter Person ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            // Check if person is linked to a patient
            PreparedStatement check = conn.prepareStatement("SELECT * FROM Patient WHERE PersonID=?");
            check.setInt(1, id);
            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                System.out.println("❌ Cannot delete! This person is linked to a patient record.");
                return;
            }

            PreparedStatement ps = conn.prepareStatement("DELETE FROM Person WHERE PersonID=?");
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Person deleted successfully!");
            else
                System.out.println("❌ Person ID not found!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- PATIENT METHODS ----------------
    private void addPatient(Scanner sc) {
        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();
            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();
            System.out.print("Enter Type (InPatient/OutPatient): ");
            String type = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement("INSERT INTO Person(Name,Age,Gender) VALUES(?,?,?)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int personID = 0;
            if (rs.next())
                personID = rs.getInt(1);

            PreparedStatement ps2 = conn
                    .prepareStatement("INSERT INTO Patient(PersonID,Disease,PatientType) VALUES(?,?,?)");
            ps2.setInt(1, personID);
            ps2.setString(2, disease);
            ps2.setString(3, type);
            ps2.executeUpdate();

            System.out.println("✅ Patient added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void viewPatients() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(
                    "SELECT p.PatientID, pe.Name, pe.Age, pe.Gender, p.Disease, p.PatientType " +
                            "FROM Patient p JOIN Person pe ON p.PersonID = pe.PersonID");
            System.out.println("\n--- Patients List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("PatientID") +
                        ", Name: " + rs.getString("Name") +
                        ", Age: " + rs.getInt("Age") +
                        ", Gender: " + rs.getString("Gender") +
                        ", Disease: " + rs.getString("Disease") +
                        ", Type: " + rs.getString("PatientType"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- DOCTOR METHODS ----------------
    private void addDoctor(Scanner sc) {
        try {
            System.out.print("Enter Doctor Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Specialization: ");
            String spec = sc.nextLine();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO Doctor(Name,Specialization) VALUES(?,?)");
            ps.setString(1, name);
            ps.setString(2, spec);
            ps.executeUpdate();
            System.out.println("✅ Doctor added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void viewDoctors() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM Doctor");
            System.out.println("\n--- Doctors List ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("DoctorID") +
                        ", Name: " + rs.getString("Name") +
                        ", Specialization: " + rs.getString("Specialization"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- APPOINTMENT ----------------
    private void scheduleAppointment(Scanner sc) {
        try {
            System.out.println("Available Patients:");
            viewPatients();
            System.out.println("Available Doctors:");
            viewDoctors();

            System.out.print("Enter Patient ID: ");
            int pid = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Doctor ID: ");
            int did = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Appointment Date (yyyy-MM-dd HH:mm): ");
            String date = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO Appointment(PatientID,DoctorID,AppointmentDate) VALUES(?,?,?)");
            ps.setInt(1, pid);
            ps.setInt(2, did);
            ps.setString(3, date);
            ps.executeUpdate();
            System.out.println("✅ Appointment scheduled successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        HospitalManagementSystem hms = new HospitalManagementSystem();
        hms.runMenu();
    }
}
