public class Wolf extends WildAnimal{
    private final String species;

    public Wolf(String species, int power) {
        super(power);
        this.species = species;
    }

    @Override
    public void makeSound() {
        System.out.println("У-у-у!");
    }

    @Override
    public String getType() {
        return species;
    }
}
