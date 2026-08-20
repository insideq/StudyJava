public abstract class WildAnimal implements Animal {
    private int power;

    public WildAnimal(int power) {
        this.power = power;
    }

    public int getPower(){
        return power;
    }
}
