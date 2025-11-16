package proxy;

public class Main {

    public static void main(String[] args) {

        Exchange tradingApp = new TradingAppProxy(5000); // initial balance = ₹5000
        tradingApp.placeOrder("AAPL", 30); // Should succeed
        tradingApp.placeOrder("GOOGL", 60); // Should fail due to insufficient balance

    }
}
