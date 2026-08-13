public class Main {
    public static void main(String[] args) {
        Item[] items = new Item[5];

        items[0] = new Weapon("Топор", 5, 15);
        items[1] = new Potion("Малое зелье", 1, 10);
        items[2] = new Weapon("Кувалда", 15, 25);
        items[3] = new Weapon("Лук", 3, 20);
        items[4] = new Potion("Среднее зелье", 1, 20);

        for(Item item : items){
            if (item instanceof Usable) { // проверка типов
                ((Usable)item).use(); // нисходящее преобразование
            }
        }

        Inventory.sortByWeight(items);

        System.out.println("Сортировка:");
        for(Item item : items){
            System.out.println("Название предмета: " + item.getName() + ", Вес: " + item.getWeight());
        }
    }
}