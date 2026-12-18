package multithreading;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


class SharedData{
    private int value = 100;
    ReadWriteLock lock = new ReentrantReadWriteLock();

    public void readDate(){
        lock.readLock().lock();

        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " reading value: " + value
            );

        } finally {
            lock.readLock().unlock();
        }
    }

    // Write operation
    public void writeData(int newValue) {

        lock.writeLock().lock();

        try {
            System.out.println(
                    Thread.currentThread().getName()
                            + " updating value"
            );

            value = newValue;

            System.out.println("Updated value: " + value);

        } finally {
            lock.writeLock().unlock();
        }
    }
}
public class ReadWriteExample {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        Thread t1 = new Thread(() -> data.readDate(), "Reader-1");

        Thread t2 = new Thread(() -> data.readDate(), "Reader-2");

        Thread t3 = new Thread(() -> data.writeData(500), "Writer");

        t1.start();
        t2.start();
        t3.start();

    }
}
//t1 starts and requests the read lock.
//t2 also requests the read lock.
//Both readers can read simultaneously.
//t3 requests the write lock.
//The writer waits until existing readers release their locks.
//The writer updates the value to 500.
//The writer releases its lock.