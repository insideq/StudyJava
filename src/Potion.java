public class Potion extends Item implements Usable{
    int healPower;

    Potion(String name, int weight, int healPower) {
        super(name, weight);
        this.healPower = healPower;
    }

    @Override
    public void use() {
        System.out.printf("Вы восстановили %d единиц здоровья!\n", healPower);
    }
}
