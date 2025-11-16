package strategy;

public class UpiPaymentStrategy implements PaymentStrategy{

    @Override
    public void pay(int amount) {
        System.out.println("Payment done using UPI");
    }
}
