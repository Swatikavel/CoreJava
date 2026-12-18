package exceptionhandling;

class Bank{
    double balance =10000;
    void withdraw(double amount){
        if(amount <=0){
            throw new  IllegalArgumentException("Invalid withdraw ");
        }
        balance=balance-amount;
        System.out.println("Withdraw Successfully ");
        System.out.println("Remaining Balance:" + balance);
    }
}
public class BankDemo {
    public static void main(String[] args) {
Bank bank = new Bank();
try{
    bank.withdraw(3000);
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
    }
}
