class Professor {
    private String professorName;
    private String specialization;

    // Constructor
    public Professor(String professorName, String specialization) {
        this.professorName = professorName;
        this.specialization = specialization;
    }

    // Display professor info
    public void displayProfessor() {
        System.out.println("Professor Name: " + professorName);
        System.out.println("Specialization: " + specialization);
    }
}

class Department {
    private String departmentName;
    private Professor professor; // Composition: Department HAS-A Professor

    // Constructor creates Professor object
    public Department(String departmentName, String professorName, String specialization) {
        this.departmentName = departmentName;
        this.professor = new Professor(professorName, specialization); // tightly coupled
    }

    // Display department info along with professor info
    public void displayDepartment() {
        System.out.println("Department Name: " + departmentName);
        professor.displayProfessor();
    }
}

class University {
    private String universityName;
    private Department department; // Composition: University HAS-A Department

    // Constructor creates Department (which creates Professor)
    public University(String universityName, String departmentName, String professorName, String specialization) {
        this.universityName = universityName;
        this.department = new Department(departmentName, professorName, specialization);
    }

    // Display university info along with department (and professor) info
    public void displayUniversity() {
        System.out.println("University Name: " + universityName);
        department.displayDepartment();
    }
}

public class UniversityManagementSystem {
    public static void main(String[] args) {
        // Example Scenario
        University uni = new University("National University", 
                                        "Computer Science", 
                                        "Dr. Ali", 
                                        "Artificial Intelligence");

        uni.displayUniversity();
    }
}
