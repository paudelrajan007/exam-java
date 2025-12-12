class Bmw{
    String color;
    void drive(int speed ){
        System.out.println("Car color is : "+color+".");
        System.out.println("Car is driving at " +speed + "km/h");
    }
}
public class Car {
    public static void main(String[] args){
 Bmw c= new Bmw ();
 c.color = "blue";
 c.drive(70);
    }
}