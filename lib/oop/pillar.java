package lib.oop;

class pillar {
    void sound() {
        System.out.println("Meau Meau");
    }
}

class Dogg extends pillar {

    void sound() {

        System.out.println("Dog is Barking");
    }

}

class Lion extends pillar {
    void sound() {
        System.out.println("Lion is Roaring");
    }
}

class Wolf extends pillar {
    void sound() {
        System.out.println("Wolf is Wimpering");
    }

    public static void main(String[] args) {

        pillar p = new Dogg();
        System.out.println();
        p.sound();
        p = new Lion();
        p.sound();
        p = new Wolf();
        p.sound();
    }
}