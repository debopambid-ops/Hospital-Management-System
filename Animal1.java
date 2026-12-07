abstract class Animal {
    abstract void walks();
    Animal() {
        System.out.println("You created an animal");
    }
    public void eats() {
        System.out.println("Animal eats");
    }
}

class Horse extends Animal{
    Horse() {
        System.out.println("You created a horse");
    }
    void walks() {
        System.out.println("Horse walks on 4 legs");
    }
}

class Chicken extends Animal{
    void walks() {
        System.out.println("Chicekn walks on 2 legs");
    }
}

public class Animal1 {
    public static void main(String args[]) {
        Horse h = new Horse();
        h.walks();
        h.eats();
    }
}