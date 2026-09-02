public class ConstructionCompany {
    public static Building[] buildings = new Building[5];
    public static int countFloors(Building[] buildings){
        int countFloors = 0;
        for (Building building : buildings){
            if (building != null) {  // Проверка на null
                countFloors += building.floors;
            }
        }
        return countFloors;
    }
}
