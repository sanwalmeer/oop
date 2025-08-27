package lib.oop;

public class countertask {
    static int count = 0;

    countertask() {
        count++;
    }

    void display() {
        System.out.println("Total number of object with static keyword " + count);
    }
}

class Test1 {
    public static void main(String[] args) {
        countertask t1 = new countertask();
        t1.display();
        countertask t2 = new countertask();
        t2.display();
        countertask t3 = new countertask();
        t3.display();

    }
}