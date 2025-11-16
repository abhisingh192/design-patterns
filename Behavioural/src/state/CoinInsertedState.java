package state;

public class CoinInsertedState implements State {

    @Override
    public void insertCoin(VendingMachine vendingMachine) {
        System.out.println("Coin already inserted.");
    }

    @Override
    public void pressButton(VendingMachine vendingMachine) {
        System.out.println("Button pressed. Dispensing item...");
        vendingMachine.setState(new NoCoinInsertedState());
    }
}
