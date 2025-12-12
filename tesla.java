class Car{
    String color;
    void drive( int speed){
        System.out.println("Car color is " + color + " speed is " + speed);
    }
}
public class tesla{
    public  static void main (String[] arg){
        Car c = new Car();
        c.color = "blue";
        c. drive(60);
    }
}