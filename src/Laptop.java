public class Laptop extends Device{
    private int batteryLife;

    public Laptop(String model, int powerWatt, boolean isOn, int batteryLife) {
        super(model, powerWatt, isOn);
        this.batteryLife = batteryLife;
    }

    public int getBatteryLife() {
        return batteryLife;
    }
}
