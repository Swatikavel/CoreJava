package exceptionhandling;

public class PropagationDemo {

        static void method3 () {
            int result = 100 / 0;
        }
        static void method2 () {
            method3();
        }
        static void method1 () {
            try {
                method2();
            } catch (ArithmeticException e) {
                System.out.println("Cannot Divided by Zero");
            }
        }
    public static void main(String[] args) {
        PropagationDemo.method1();

    }

}
