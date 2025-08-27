package lib.oop;

public class Boook {
    int id;
    String tittle;
    double price;

    Boook(int id, String t, double p) {
        this.id = id;
        this.tittle = t;
        this.price = p;
    }

    void display() {
        System.out.println("Book ID: " + id + ", Title: " + tittle + ", Price: " + price);
    }

    static Boook updatePrice(Boook p) {
        p.price = p.price * 1.10;
        return p;
    }

    public static void main(String[] args) {
        Boook[] barray = new Boook[5];
        barray[0] = new Boook(1, "OOP", 234);
        barray[1] = new Boook(2, "DSA", 156);
        barray[2] = new Boook(3, "DBMS", 180);
        barray[3] = new Boook(4, "LA", 765);
        barray[4] = new Boook(5, "DE", 234);

        System.out.println("Before Price Update:");
        for (Boook book : barray) {
            book.display();
        }

        for (int i = 0; i < barray.length; i++) {
            barray[i] = updatePrice(barray[i]);
        }

        System.out.println("\nAfter Price Update:");
        for (Boook book : barray) {
            book.display();
        }
    }
}
