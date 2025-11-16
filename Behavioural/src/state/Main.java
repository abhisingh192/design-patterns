package state;

public class Main {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();

        vendingMachine.pressButton(); // Please insert a coin first.
        vendingMachine.insertCoin();   // Coin inserted.
        vendingMachine.pressButton();  // Button pressed. Dispensing item...
        vendingMachine.pressButton();  // Please insert a coin first.
    }
}
