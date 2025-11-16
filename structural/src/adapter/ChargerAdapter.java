package adapter;

public class ChargerAdapter implements RoundPinSocket {
    private FlatPinCharger flatPinCharger;

    public ChargerAdapter(FlatPinCharger flatPinCharger) {
        this.flatPinCharger = flatPinCharger;
    }

    @Override
    public void plugIn() {
        flatPinCharger.connectFlatPin();
    }
}
