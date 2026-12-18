package multithreading;
import java.util.concurrent.locks.ReentrantLock;

class Employee{
    ReentrantLock lock = new ReentrantLock();
    void methodA(){
        lock.lock();
        try {
            System.out.println("Inside method A");
            methodB();
        }finally {
            lock.unlock();
        }
    }
    void methodB() {

        lock.lock();

        try {
            System.out.println("Inside Method B");

        } finally {
            lock.unlock();
        }
    }

}
public class LockExample {
    public static void main(String[] args) {
        Employee e = new Employee();
        Thread t1 = new Thread(() -> e.methodA());
        t1.start();
    }

}
