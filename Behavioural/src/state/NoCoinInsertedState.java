package state;

public class NoCoinInsertedState implements State {

    @Override
    public void insertCoin(VendingMachine vendingMachine) {
        System.out.println("Coin inserted.");
        vendingMachine.setState(new CoinInsertedState());
    }

    @Override
    public void pressButton(VendingMachine vendingMachine) {
        System.out.println("Please insert a coin first.");
    }
}
