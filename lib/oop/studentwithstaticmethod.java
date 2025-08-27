package lib.oop;

public class studentwithstaticmethod {
    int rollno;
    String name;
    static String college = "ITS";

    studentwithstaticmethod(int r, String n) {
        this.rollno = r;
        this.name = n;
    }

    public static void change(String colg) {
        college = colg;
    }

    void display() {
        System.out.println("Student name " + name + "Student RollNo   " + rollno + "Student colge name   " + college);
    }
}

class Test4 {
    public static void main(String[] args) {
        System.out.println();
        System.out.println();
        studentwithstaticmethod s1 = new studentwithstaticmethod(2, "Ali");
        System.out.println();
        s1.display();
        System.out.println("After  changing data");
        studentwithstaticmethod.change("BIT");
        s1.display();
    }
}
