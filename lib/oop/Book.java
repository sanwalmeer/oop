package lib.oop;

public class Book {
    private int id;
    private double price;

    // Default constructor
    public Book() {
    }

    // Parameterized constructor
    public Book(int i, double price) {
        this.id = i;
        this.price = price;
    }

    // Copy constructor
    public Book(Book p) {
        this.id = p.id;
        this.price = p.price;
    }

    // Static method to return the more expensive book
    public static Book getExpensive(Book p1, Book p2) {
        if (p1.price > p2.price) {
            return p1;
        } else {
            return p2;
        }
    }

    // Instance method to compare current book with another
    public void getExpensive(Book p1) {
        if (this.price > p1.price) {
            System.out.println("Current book price is greater");
        } else if (this.price < p1.price) {
            System.out.println("Given book price is greater");
        } else {
            System.out.println("Both books have the same price");
        }
    }

    // Display method
    public void display() {
        System.out.println("Book ID: " + id + ", Book price: " + price);
    }
}

class Test {
    public static void main(String[] args) {
        Book p2 = new Book(1, 390);
        Book p3 = new Book(2, 270);
        Book p4 = new Book(p3);

        Book expensive = Book.getExpensive(p2, p3);
        expensive.display();
    }
}
