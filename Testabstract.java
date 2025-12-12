abstract class Animal{
    String name;
    abstract void eat();
       

    
}
class Dog extends Animal{
    void eat(){
        System.out.println(name+"is eating ");
    }
void bark () {
    System.out.print(name+" barking");
}
}
public class Testabstract{
    public static void main(String[] args){
    Dog dog = new Dog();
    dog. name="puppy";
    dog.eat();
    dog.bark();
}
}