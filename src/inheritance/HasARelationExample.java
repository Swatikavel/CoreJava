package inheritance;
class Engine {
    void start() {
        System.out.println("Engine starts");
    }
}

class Car {
    Engine engine = new Engine();

    void drive() {
        engine.start();
        System.out.println("Drive Slow");
    }
}
public class HasARelationExample {
   public static void main(String[] args) {
Car c = new Car();
c.drive();
    }
}
