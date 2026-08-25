public abstract class Vehicle implements Drivable{
    private final String licensePlate;
    private int speed;

    public Vehicle(String licensePlate, int speed) {
        this.licensePlate = licensePlate;
        this.speed = speed;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public int getSpeed() {
        return speed;
    }

    public void accelerate(int delta){
        if (speed + delta >= 0){
            this.speed = speed + delta;
        } else {
            System.out.println("Скорость не может быть отрицательной");
        }
    }

    @Override
    public void drive(){
        System.out.printf("Транспортное средство %s едет со скоростью %d км/ч%n", licensePlate, speed);
    }
}
