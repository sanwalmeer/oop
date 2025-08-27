package lib.oop;

public class ArrayObjectPassing {
    public static void main(String[] args) {
        // student s = new student();
        // s.display();

        // student s1 = new student(1, 34);
        // s.display();

        // student s2 = new student(s1);
        // s.display();

        
        student[] s = new student[100];
        for (int i = 0; i < s.length; i++) {
            s[i] = new student();
            System.out.println(s[i]);
        }
    }
}