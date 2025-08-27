package lib.oop;

// Base class Car
class Car {
    // Data members
    private String carName;
    private boolean ignition;
    private int currentSpeed;

    public Car() {
        carName = "Unknown";
        ignition = false;
        currentSpeed = 0;
    }

    public Car(String carName, boolean ignition, int currentSpeed) {
        this.carName = carName;
        this.ignition = ignition;
        this.currentSpeed = currentSpeed;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public void setIgnition(boolean ignition) {
        this.ignition = ignition;
    }

    public void setCurrentSpeed(int currentSpeed) {
        this.currentSpeed = currentSpeed;
    }

    public String getCarName() {
        return carName;
    }

    public boolean getIgnition() {
        return ignition;
    }

    public int getCurrentSpeed() {
        return currentSpeed;
    }

    public void setSpeed(int speed) {
        this.currentSpeed = speed;
    }
}

class Convertible extends Car {
    private boolean top;

    public Convertible() {
        super();
        this.top = false;
    }

    public Convertible(String carName, boolean ignition, int currentSpeed, boolean top) {
        super(carName, ignition, currentSpeed);
        this.top = top;
    }

    public void setTop(boolean top) {
        this.top = top;
    }

    public void show() {
        System.out.println("Car Name: " + getCarName());
        System.out.println("Ignition: " + getIgnition());
        System.out.println("Current Speed: " + getCurrentSpeed());
        System.out.println("Top Status: " + top);
    }
}

public class Main {
    public static void main(String[] args) {
        Convertible c1 = new Convertible();
        c1.setCarName("Toyota Supra");
        c1.setIgnition(true);
        c1.setSpeed(120);
        c1.setTop(true);
        System.out.println("Convertible 1 Details:");
        c1.show();
        System.out.println();
        Convertible c2 = new Convertible("BMW Z4", true, 90, false);
        System.out.println("Convertible 2 Details:");
        c2.show();
    }
}
