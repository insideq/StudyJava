public class Main {
    public static void main(String[] args) {
        Fleet.vehicles[0] = new Car("A412вР12".trim().toUpperCase(), 190, 4);
        Fleet.vehicles[1] = new Truck("Х231тН62".trim().toUpperCase(), 90, 20, 0);
        Fleet.vehicles[2] = new Truck("к231АС152".trim().toUpperCase(), 85, 40, 2);
        Fleet.vehicles[3] = new Car("Н231РО173".trim().toUpperCase(), 120, 3);
        Fleet.vehicles[4] = new Car("в123ам52".trim().toUpperCase(), 152, 5);

        for (Vehicle vehicle : Fleet.vehicles){
            if (vehicle instanceof Truck){
                Truck truck = (Truck) vehicle;
                System.out.println("Грузовик: " + truck.getLicensePlate());
                System.out.println("Текущая загрузка: " + truck.getCurrentLoad());
                truck.load(15);
                System.out.println("После загрузки: " + truck.getCurrentLoad());
            }
        }

        Fleet.sortBySpeed(Fleet.vehicles);

        for (Vehicle vehicle : Fleet.vehicles){
            System.out.println(vehicle.getLicensePlate() + " " + vehicle.getSpeed() + " км/ч");
        }

        for (Vehicle vehicle : Fleet.vehicles) {
            if (vehicle != null) {
                vehicle.drive();
            }
        }

        for (Vehicle vehicle : Fleet.vehicles){
            if (vehicle instanceof Car){
                Car car = (Car) vehicle;
                System.out.println("Автомобиль: " + car.getLicensePlate());
                System.out.println("Текущая скорость: " + car.getSpeed());
                car.accelerate(25);
                System.out.println("Скорость после изменения: " + car.getSpeed());
            }
        }
    }
}