package encapsulation;

class Counter{
    private int count;
    public void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }
}
public class WithoutGetterSetter {
    static void main() {
        Counter c = new Counter();
        c.increment();
        System.out.println(c.getCount());
    }

}
