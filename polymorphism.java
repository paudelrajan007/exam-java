class Animal {
     void sound() { 
        System.out.println("Animal"); } 
        
        }

class Dog extends Animal {
    
     void sound()
     
     {
         System.out.println("Dog"); } 
     
     }

public class polymorphism {
    public static void main(String[] args) {
        Animal a = new Dog();  // Parent ref, child object
        a.sound();             // Calls Dog's version
    }
}
