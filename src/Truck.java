public class Truck extends Vehicle{
    private int loadCapacity;
    private int currentLoad;

    public Truck(String licensePlate, int speed, int loadCapacity, int currentLoad) {
        super(licensePlate, speed);
        this.loadCapacity = loadCapacity;
        this.currentLoad = currentLoad;
    }

    public int getLoadCapacity() {
        return loadCapacity;
    }

    public int getCurrentLoad() {
        return currentLoad;
    }

    public void load(int weight){
        if (currentLoad + weight <= loadCapacity){
            currentLoad = currentLoad + weight;
        } else {
            System.out.println("Превышена грузоподъемность");
        }
    }
}
