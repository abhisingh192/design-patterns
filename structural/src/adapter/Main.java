package adapter;

public class Main {
    public static void main(String[] args) {
        FlatPinCharger flatPinCharger = new FlatPinCharger();
        RoundPinSocket adapter = new ChargerAdapter(flatPinCharger);
        adapter.plugIn();
    }
}
