package abstractioninoops;

interface Payment{
    void pay();
}
class UpiPayment implements Payment{
public void pay(){
    System.out.println("Payment Through UPI");
}
}
class CardPayment implements Payment{
    public void pay(){
        System.out.println("Payment Through Card");
    }
}
class OnlinePayment implements Payment{
    public void pay(){
        System.out.println("Payment Through Online Application");
    }
}
 class PaymentService { //Defines a utility class named PaymentService to handle payment execution.
void processPayment (Payment payment){//Defines a method that accepts a parameter of type Payment.
    //allowing it to accept any object that implements the Payment interface (such as UpiPayment, CardPayment, or OnlinePayment).
    payment.pay();
    //allowing it to accept any object that implements the Payment interface (such as UpiPayment, CardPayment, or OnlinePayment).
}
}
public class MainClass {
    public static void main(String[] args) {
        PaymentService service = new PaymentService();
        service.processPayment(new UpiPayment());
        service.processPayment(new CardPayment());
        service.processPayment(new OnlinePayment());

    }

}

