class Animal{
    String name;
    void  eat(){
        System.out.println(name+" is eating");

 }
    }
    class Dog extends Animal{
 void bark(){
    System.out.println(name+" is barking");
    }
}
public class puppy{
    public static void main(String[] args) {
         Dog dog=new Dog();
         dog.name="puppy";
         dog.eat();
         dog.bark();
    }
}