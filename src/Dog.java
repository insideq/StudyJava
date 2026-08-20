public class Dog extends Pet{
    private final String species;

    public Dog(String species, String ownerName) {
        super(ownerName);
        this.species = species;
    }

    @Override
    public void makeSound() {
        System.out.println("Гав-гав!");
    }

    @Override
    public String getType() {
        return species;
    }
}
