package lib.oop;

class Bank {

    String name;

    Bank(String n) {
        this.name = n;
    }

    void display(Employee e) {
        e.print();
    }
}

class Employee {
    int id;

    Employee(int i) {
        this.id = i;
    }

    void print() {
        System.out.println("Id" + id);
    }

}

public class association {
    public static void main(String[] args) {
        System.out.println();
        System.out.println();
        System.out.println();
        Bank b = new Bank("Meezan Bank");
        Employee e = new Employee(32);
        b.display(e);
        b = null;
        System.out.println(b.name);
    }
}
