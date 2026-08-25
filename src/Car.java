public class Car extends Vehicle{
    private int doors;

    public Car(String licensePlate, int speed, int doors) {
        super(licensePlate, speed);
        this.doors = doors;
    }

    public int getDoors() {
        return doors;
    }
}
