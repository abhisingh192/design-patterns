package proxy;

public class TradingAppProxy implements Exchange{

    private NSEExchange nseExchange = new NSEExchange();
    private double accountBalance;

    public TradingAppProxy(double accountBalance) {
        this.accountBalance = accountBalance;
    }


    @Override
    public void placeOrder(String stock, int quantity) {

        double orderCost = quantity * 100; // Assume each stock costs 100 for simplicity

        if (accountBalance >= orderCost) {
            nseExchange.placeOrder(stock, quantity);
            accountBalance -= orderCost;
            System.out.println("Order placed successfully. Remaining balance: " + accountBalance);
        } else {
            System.out.println("Insufficient balance to place the order.");
        }
    }
}
