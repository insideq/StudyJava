public class Zoo {
    Animal[] animals = new Animal[10];
    static void feedAll(Animal[] animals){
        for (Animal animal : animals){
            if (animal != null) {
                System.out.println("Животное " + animal.getType() + " ест корм");
            }
        }
    }
}
