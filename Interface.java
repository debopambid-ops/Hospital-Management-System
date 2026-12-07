interface Animal {
    int eyes = 2;
    void walks();
}

interface Herbivore {
}

class Horse implements Herbivore,Animal{
    public void walks() {
        System.out.println("Walks on 4 legs");
    }
}


public class Interface {
    public static void main(String args[]) {
        Horse h = new Horse();
        h.walks();
    }
}