package exceptionhandling;


class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

public class ClassCastExample {
    public static void main(String[] args) {
        Animal a = new Dog();

        // Invalid downcasting
        Cat c = (Cat) a;

        c.meow();
    }
}
//ClassCastException is a runtime exception that occurs when we try to convert an object from one class type to another incompatible class type.