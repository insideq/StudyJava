public abstract class Device implements Electronic{
    private final String model;
    private int powerWatt;
    private boolean isOn = false;

    public Device(String model, int powerWatt, boolean isOn) {
        this.model = model;
        this.powerWatt = powerWatt;
        this.isOn = isOn;
    }

    public String getModel() {
        return model;
    }

    public int getPowerWatt() {
        return powerWatt;
    }

    public boolean isOn() {
        return isOn;
    }

    @Override
    public void turnOn(){
        isOn = true;
        System.out.printf("Устройство %s включено\n", model);
    }

    @Override
    public void turnOff(){
        isOn = false;
        System.out.printf("Устройство %s выключено\n", model);
    }
}
