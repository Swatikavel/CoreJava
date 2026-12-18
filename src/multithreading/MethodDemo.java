package multithreading;

public class MethodDemo extends Thread  {
    MethodDemo(String name){
        super(name);
    }
    @Override
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName()+ " - Priority: " + Thread.currentThread().getPriority()+ "- Count: " +1);
            try {
                Thread.sleep(100);
            } catch (Exception e) {

            }
        }
    }

    public static void main(String[] args) {
        MethodDemo l = new MethodDemo("Low Priority Thread");
        MethodDemo m = new MethodDemo("Medium Priority Thread");
        MethodDemo h = new MethodDemo("High Priority Thread");
        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        h.setPriority(Thread.MAX_PRIORITY);
        l.start();
        m.start();
        h.start();
    }
}
