package exceptionhandling;
// Custom checked exception
class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
public class CustomExceptionBankExample {
    static void withdraw(double balance, double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "Insufficient account balance"
            );
        }

        System.out.println("Withdrawal successful");
    }

    public static void main(String[] args) {

        try {
            withdraw(5000, 8000);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }

    }
