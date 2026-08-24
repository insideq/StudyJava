public class Main {
    public static void main(String[] args) {
        Store.devices[0] = new Laptop("Honor MagicBook X16", 160, true,100);
        Store.devices[1] = new Laptop("Apple MacBook 15 2026", 150, false, 260);
        Store.devices[2] = new Smartphone("Honor 20 256GB", 50, true, 48);
        Store.devices[3] = new Smartphone("Apple IPhone 16 128GB", 75, true, 16);
        Store.devices[4] = new Smartphone("Samsung Galaxy S25 512gb", 125, false, 64);

        for(Device device : Store.devices){
            if (device != null && !device.isOn()){
                device.turnOn();
            }
        }

        System.out.println("\nНайденные модели: ");
        Device[] findModels = Store.findByModel(Store.devices, "Honor");
        for(Device findDevice : findModels){
            if (findDevice != null)
                System.out.println(findDevice.getModel());
        }
    }
}