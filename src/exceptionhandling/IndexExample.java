package exceptionhandling;

public class IndexExample {
    public static void main(String[] args)
    {
        int[ ] list = new int[4];
        System.out.println(list[4]);

        int a = 20;
        int b = 30;
        int c = 10;
        int x = (a * b)/(a - b + c);
        System.out.println("Result: " +x);

    }

}
