package multithreading;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class ExampleCallable {
    public static void main(String[] args)throws Exception {
        //1. Define the callable task
        Callable<String> task =()-> "Hello from background thread";
        // 2. Wrap it in a FutureTask (which implements Runnable & Future)
        FutureTask<String> future = new FutureTask<>(task);
        // 3. Run it in a regular Thread
        new Thread(future).start();
        // 4. Get the returned result
        System.out.println(future.get());
        }
}