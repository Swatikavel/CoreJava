package generics;

 class Box <T> {
    private T value;

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}
public class AnotherExample {
    public static void main(String[] args) {
        Box<Integer> box = new Box<>(); // Box is now type-safe
        box.setValue(1); // No issue its an Integer
       // String i = (String) box.getValue(); // EXCEPTION !!!
        Integer i =box.getValue();
        System.out.println(i);
//        System.out.println(box);
//        System.out.println(box.getValue());
    }
}
