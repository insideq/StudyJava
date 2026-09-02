public class ResidentialBuilding extends Building{
    private int apartments;

    public ResidentialBuilding(String address, int floors, int apartments) {
        super(address, floors);
        this.apartments = apartments;
    }

    public int getApartments() {
        return apartments;
    }
}
