package lib.oop;

import java.util.Scanner;

public class student {
    private int id;
    private int age;
    Scanner sc = new Scanner(System.in);

    student() {
        System.out.println("Enter Student id");
        id = sc.nextInt();
        System.out.println("Enter Stuent Age");
        age = sc.nextInt();

    }

    student(int id, int age) {
        this.id = id;
        this.age = age;
    }

    student(student s) {
        this.id = s.id;
        this.age = s.age;
    }

    void display() {
        System.out.println("This is the id of student" + id);
        System.out.println("This is the age of student" + age);
    }
}