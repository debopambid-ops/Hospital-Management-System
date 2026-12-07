import bank;
class Shape {
    public void area() {
        System.out.println("Prints area");
    }
}

class Triangle extends Shape {              //Inheritence
    public void area(int h, int b) {
        System.out.println("Area : " + (1/2*b*h));
    }
}

class EquilateralTraingle extends Triangle {    //Multi-level Inheritence
    public void area(int h, int b) {
        System.out.println("Area : "+(1/2 *b*h));
    }
}

class Square extends Shape {                //Hierarchial Inheritence
    public void area(int side) {
        System.out.println("Area : " + (side*side));
    }
}

//Hybrid Inheritence - Having both types of inheritence


public class Inheritence {
    public static void main(String args[]) {
        bank.Account b1 = new bank.Account();
        b1.name = "Samay";
    }
}