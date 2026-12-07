// class Pen {
//     String color;
//     String type;

//     public void write() {
//         System.out.println("Writing with a " + color + " " + type + " pen....");
//     }

//     public void printColor() {
//         System.out.println(this.color);
//     }
// }

class Student {
    String name;
    int age;

    void printInfo(String name) {
        System.out.println("Name : " + name);
    }

    void printInfo(int age){
        System.out.println("Age : " + age);
    }

    void printInfo(String name, int age) {
        System.out.println(name + " " + age);
    }

    // Student(Student s2) {
    //     // System.out.println("Constructor called : ");
    //     this.name = s2.name;
    //     this.age = s2.age;
    //     System.out.println("Name : " + this.name);
    //     System.out.println("Age : "  + this.age);
    // }

    // Student() {

    // }
}

public class OOPS {
    public static void main(String[] args) {
        // Pen pen1 = new Pen();
        // pen1.color = "blue";
        // pen1.type = "gel";

        // pen1.write();

        // Pen pen2 = new Pen();
        // pen2.color = "black";
        // pen2.type = "balllpoint";

        // pen1.printColor();
        // pen2.printColor();

        Student s1 = new Student();
        s1.name = "sharon";
        s1.age = 19;

        s1.printInfo(s1.name, s1.age);
        s1.printInfo(s1.name);
        s1.printInfo(s1.age);

        // Student s2 = new Student(s1);
        // s2.name = "samay";
        // s2.age = 29;
    }
}
