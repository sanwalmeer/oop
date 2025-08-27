package lib.oop;

public class Employ {
    int id;
    String name;
    int experience;
    double salary;

    Employ(int i, String n, int e, double s) {
        this.id = i;
        this.name = n;
        this.experience = e;
        this.salary = s;
    }

    public void display() {
        System.out.println(
                "Employ ID: " + id +
                        " | Name: " + name +
                        " | Experience: " + experience + " years" +
                        " | Salary: $" + salary);
    }

    static Employ promote(Employ em) {
        if (em.experience >= 5) {
            em.salary += em.salary * 0.20;
            System.out.println(em.name + " is promoted with a 20% salary increase.");
        } else {
            System.out.println(em.name + " has less than 5 years of experience. Not eligible for promotion.");
        }
        return em;
    }

    public static void main(String[] args) {
        Employ[] employArray = new Employ[5];
        employArray[0] = new Employ(2, "Asad", 4, 2300);
        employArray[1] = new Employ(4, "Ahmad", 6, 234);
        employArray[2] = new Employ(5, "Hassan", 7, 435);
        employArray[3] = new Employ(6, "Subhan", 3, 2300);
        employArray[4] = new Employ(7, "Dalal", 9, 2300);

        System.out.println("Before Promotion:");
        for (Employ emp : employArray) {
            emp.display();
        }

        System.out.println("\nApplying Promotions:");
        for (int i = 0; i < employArray.length; i++) {
            promote(employArray[i]);
        }

        System.out.println("\nAfter Promotion:");
        for (Employ emp : employArray) {
            emp.display();
        }
    }
}
