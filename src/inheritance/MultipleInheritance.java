package inheritance;

class Parent1 {
//    void show(){
//        System.out.println("Watching TV");
//    }
}
class Parent2 extends Parent1 {
    void show(){
        System.out.println("Remote");
    }}
class Child1 extends  Parent2{
    void Display(){
        System.out.println("Cell Running ");
    }
}
public class MultipleInheritance {
    static void main() {
      Child1 c1 = new Child1();
      c1.show();
    }

}
