public class Fleet {
    public static Vehicle[] vehicles = new Vehicle[5];

    public static void sortBySpeed(Vehicle[] vehicles){
        for (int i = 0; i < vehicles.length - 1; i++){
            int maxIndex= i;
            for (int j = i + 1; j < vehicles.length; j++) {
                if (vehicles[j].getSpeed() > vehicles[maxIndex].getSpeed()){
                    maxIndex = j;
                }
            }
            if (maxIndex != i){
                Vehicle temp = vehicles[i];
                vehicles[i] = vehicles[maxIndex];
                vehicles[maxIndex] = temp;
            }
        }
    }
}
