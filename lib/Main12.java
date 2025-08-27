package lib;

abstract class Remote {
    boolean on;
    boolean off;

    abstract void show();
}

class DVDReader extends Remote {
    String color;
    double size;
    double weight;
    String processorType;

    DVDReader(boolean on, boolean off, String color, double size, double weight, String processorType) {
        this.on = on;
        this.off = off;
        this.color = color;
        this.size = size;
        this.weight = weight;
        this.processorType = processorType;
    }

    @Override
    void show() {
        System.out.println("DVD Reader Details:");
        System.out.println("On: " + on);
        System.out.println("Off: " + off);
        System.out.println("Color: " + color);
        System.out.println("Size: " + size + " cm");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Processor Type: " + processorType);
        System.out.println();
    }
}
class TV extends Remote {
    String color;
    int size;
    String screenType;
    TV(boolean on, boolean off, String color, int size, String screenType) {
        this.on = on;
        this.off = off;
        this.color = color;
        this.size = size;
        this.screenType = screenType;
    }
    @Override
    void show() {
        System.out.println("TV Details:");
        System.out.println("On: " + on);
        System.out.println("Off: " + off);
        System.out.println("Color: " + color);
        System.out.println("Size: " + size + " inches");
        System.out.println("Screen Type: " + screenType);
        System.out.println();
    }
}

public class Main12 {
    public static void main(String[] args) {
        Remote remote1 = new TV(true, false, "Black", 55, "LED");
        Remote remote2 = new DVDReader(false, true, "Silver", 25.5, 1.2, "Quad-Core");

        remote1.show();
        remote2.show();
    }
}
