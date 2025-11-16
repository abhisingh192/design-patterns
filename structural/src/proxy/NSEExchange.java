package proxy;

public class NSEExchange implements Exchange {

    @Override
    public void placeOrder(String stock, int quantity) {
        System.out.println("Placing order on NSE: " + quantity + " shares of " + stock);
    }
}
