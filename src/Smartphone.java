public class Smartphone extends Device{
    private int cameraMp;

    public Smartphone(String model, int powerWatt, boolean isOn, int cameraMp) {
        super(model, powerWatt, isOn);
        this.cameraMp = cameraMp;
    }

    public int getCameraMp() {
        return cameraMp;
    }
}
