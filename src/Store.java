public class Store {
    static Device[] devices = new Device[5];
    static Device[] findByModel(Device[] devices, String model){
        model = model.toLowerCase();
        int count = 0;
        for (Device device : devices){
            if (device != null && device.getModel().toLowerCase().contains(model)){
                count++;
            }
        }

        Device[] findDevices = new Device[count];
        int result = 0;
        for (Device device : devices){
            if (device != null && device.getModel().toLowerCase().contains(model)){
                findDevices[result++] = device;
            }
        }
        return findDevices;
    }
}
