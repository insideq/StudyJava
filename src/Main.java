public class Main {
    public static void main(String[] args) {
        ConstructionCompany.buildings[0] = new CommercialBuilding("Ленина, 2", 4, "Торговый центр");
        ConstructionCompany.buildings[1] = new ResidentialBuilding("Гончарова, 32", 5, 200);
        ConstructionCompany.buildings[2] = new ResidentialBuilding("Красноармейская, 44", 14, 856);
        ConstructionCompany.buildings[3] = new ResidentialBuilding("Средняя, 22", 5, 120);
        ConstructionCompany.buildings[4] = new CommercialBuilding("Солнечная, 1", 4, "Офисный центр");
        for (Building building : ConstructionCompany.buildings) {
            if (building != null) {
                building.construct();
            }
        }
        for (Building building : ConstructionCompany.buildings){
            if (building instanceof CommercialBuilding){
                System.out.printf("Адрес: %s Этажи: %d Тип: %s%n", building.address, building.floors, ((CommercialBuilding) building).getBusinessType());
            } else if (building instanceof ResidentialBuilding){
                System.out.printf("Адрес: %s Этажи: %d Квартиры: %d%n", building.address, building.floors, ((ResidentialBuilding) building).getApartments());
            }
        }
        int totalFloors = ConstructionCompany.countFloors(ConstructionCompany.buildings);
        System.out.println("Общее количество этажей: " + totalFloors);
    }
}