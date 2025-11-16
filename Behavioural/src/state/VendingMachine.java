package state;

public class VendingMachine {

    private State state = new NoCoinInsertedState();
    public void setState(State state) { this.state = state; }
    public void insertCoin() { state.insertCoin(this); }
    public void pressButton() { state.pressButton(this); }
}
