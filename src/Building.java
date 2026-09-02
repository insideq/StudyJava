public abstract class Building implements Buildable{
    protected final String address;
    protected int floors;

    public Building(String address, int floors) {
        this.address = address;
        this.floors = floors;
    }

    @Override
    public void construct(){
        System.out.printf("Здание по адресу %s построено%n", address);
    }
}
