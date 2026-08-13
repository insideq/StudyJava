public class Weapon extends Item implements Usable{
    int damage;

    Weapon(String name, int weight, int damage) {
        super(name, weight);
        this.damage = damage;
    }

    @Override
    public void use() {
        System.out.printf("Вы нанесли %d урона противнику!\n", damage);
    }
}
