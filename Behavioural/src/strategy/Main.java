package strategy;

public class Main {
    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        // pay by credit card
        cart.setPaymentStrategy(new CreditCardStrategy());
        cart.checkout(100);


    }
}
