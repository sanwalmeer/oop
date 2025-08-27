package lib.oop;

public class studetntask {
    private int rollno;
    private String name;
    static String college = "ITS";

    studetntask(int r, String n) {
        this.rollno = r;
        this.name = n;
    }

    void display() {
        System.out.println(
                "Studetent Roll No " + rollno + " Student Name " + name + " Student College Name " + college);
    }
}

class Test {
    public static void main(String[] args) {
        System.out.println();
        studetntask s1 = new studetntask(2, "ALi");
        studetntask s2 = new studetntask(4, "Hassam");
        s1.display();
        s2.display();
        studetntask.college = "BIIT";
        s1.display();
        s2.display();

    }
}