package lib.oop;

public class finalprep {
    public static void main(String[] args) {
        Student s1 = new Student("Sanwal");
        Teacher t1 = new Teacher("Rutaba");
        t1.teachessss(s1);
    }
}

class Student {
    String name;

    Student(String n) {
        this.name = n;
    }

    void showstudent() {
        System.out.println("Student name" + name);
    }

}

class Teacher {
    String tname;

    Teacher(String nam) {
        this.tname = nam;
    }

    void teachessss(Student obj) {
        System.out.println(tname + "Teaches" + obj.name);
    }

}

// // -----------------------Aggretation---Class
// class Book {
// String title;
// String author;

// Book(String title, String author) {
// this.title = title;
// this.author = author;
// }

// void displayBook() {
// System.out.println("Book: " + title + " by " + author);
// }
// }

// // Library class (Aggregation: Library HAS-A Book)
// class Library {
// Book book; // aggregation (Library has a Book)

// Library(Book book) {
// this.book = book;
// }

// void showLibraryBook() {
// System.out.println("Library contains:");
// book.displayBook();
// }
// }

// // Main class
// public class AggregationExample {
// public static void main(String[] args) {
// // Create a Book object
// Book b1 = new Book("Java Programming", "James Gosling");

// // Pass the book to the Library
// Library lib = new Library(b1);

// // Display
// lib.showLibraryBook();

// // Even if Library object is deleted, Book can still exist
// b1.displayBook();
// }
// }
// -------------------------------Composition class
// Engine class
// class Engine {
// private String type;

// public Engine(String type) {
// this.type = type;
// }

// public void start() {
// System.out.println(type + " engine is starting...");
// }
// }

// // Car class (HAS-A Engine) -> Composition
// class Car {
// private Engine engine; // Car owns the engine

// public Car() {
// // Engine is created inside Car (cannot exist without Car)
// this.engine = new Engine("V8");
// }

// public void startCar() {
// engine.start();
// System.out.println("Car is moving...");
// }
// }

// // Main class
// public class CompositionExample {
// public static void main(String[] args) {
// Car car = new Car();
// car.startCar();

// // Once Car is destroyed, Engine also is gone.
// }
// }
