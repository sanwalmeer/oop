package lib.oop;

public class withoutstatictask {
    int count = 0;

    withoutstatictask() {
        count++;
    }

    void display() {
        System.out.println("Total number of Object without static keywword " + count);
    }
}

class Test2 {
    public static void main(String[] args) {
        System.out.println();
        withoutstatictask ws1 = new withoutstatictask();
        ws1.display();
        withoutstatictask ws2 = new withoutstatictask();
        ws2.display();
        withoutstatictask ws3 = new withoutstatictask();
        ws3.display();

    }
}
