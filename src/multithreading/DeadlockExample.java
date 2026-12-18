package multithreading;

public class
DeadlockExample {
    static final Object lockA = new Object();
    static final Object lockB = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("T1 holds A");

                synchronized (lockB) {
                    System.out.println("T1 holds B");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("T2 holds B");

                synchronized (lockA) {
                    System.out.println("T2 holds A");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
//This program can deadlock if each thread acquires its first lock before attempting the second.
// The exact behavior is not guaranteed on every run.