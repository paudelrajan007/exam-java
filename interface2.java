// Interface 1
interface Animal {
    void eat();
}

// Interface 2
interface Pet {
    void play();
}

// Class implementing BOTH interfaces (multiple inheritance)
class Cat implements Animal, Pet {

    public void eat() {
        System.out.println("Cat is eating fish");
    }

    public void play() {
        System.out.println("Cat is playing with a ball");
    }
}

// Main Class
public class interface2
 {
    public static void main(String[] args) {

        Cat c = new Cat();  // create object

        c.eat();   // from Animal interface
        c.play();  // from Pet interface
    }
}
