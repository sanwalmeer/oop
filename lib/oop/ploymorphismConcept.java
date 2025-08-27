package lib.oop;

class Animal {
    void Sound() {
        System.out.println("Animal make a voice");

    }
}

class Dog extends Animal {
    @Override
    void Sound() {
        System.out.println("Dog make voice hou hou");
    }
}

class Cat extends Animal {
    void Sound() {
        System.out.println("Meow! Meow");
    }
}

public class ploymorphismConcept {
    public static void main(String[] args) {
        Animal obj;
        obj = new Dog();
        obj.Sound();

        obj = new Cat();
        obj.Sound();

    }
}
