public class Inventory {
    Item[] items = new Item[10];

    boolean addItem(Item item){
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null){
                items[i] = item;
                return true;
            }
        }
        return false;
    }

    static void sortByWeight(Item[] items){
        boolean swapped; // флаг перестановки
        for (int i = 0; i < items.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < items.length - i - 1; j++) {
                if (items[j].getWeight() > items[j+1].getWeight()) {
                    Item temp = items[j];
                    // меняем местами
                    items[j] = items[j+1];
                    items[j+1] = temp;

                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}
