package multithreading;

public class StatusExample extends Thread{
    @Override
    public void run() { // 2. Method
        System.out.println("Running");
        try{
            Thread.sleep(5000); // 3. Method
        }catch (InterruptedException e){
            System.out.println(e);
        }
    }

    public static void main(String[] args)throws InterruptedException {
StatusExample se = new StatusExample();
        System.out.println(se.getState());
        se.start(); //1.Method
        System.out.println(se.getState());
     //   System.out.println(Thread.currentThread().getState()); // Running state not show it is display Runnable
        Thread.sleep(100);
        System.out.println(se.getState());
        se.join();//4.Method
        System.out.println("Hello"); // will be print after 5 seconds
        System.out.println(se.getState());

    }
}
