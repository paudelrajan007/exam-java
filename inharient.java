class Car {
    String color;

    void drive(int speed) {
        System.out.println("Car color is : " + color);
        System.out.println("Car is driving at " + speed + " km/h");
    }
}

class Bmw extends Car {
    void sportMode() {
        System.out.println("Sport mode activated");
    }
}

public class inharient {
    public static void main(String[] args) {
        Bmw c = new Bmw();
        c.color = "Blue";    // Inherited from Car
        c.drive(70);         // Inherited from Car
        c.sportMode();       // From Bmw
    }
}
