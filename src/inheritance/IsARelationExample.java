package inheritance;

class Animal{
    void eat(){
        System.out.println("Animal eats");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog barks");
    }
}
public class IsARelationExample {
   public static void main(String[] args) {
Animal a = new Dog();
a.eat();
    }
}
