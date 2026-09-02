public class CommercialBuilding extends Building{
    private String businessType;

    public CommercialBuilding(String address, int floors, String businessType) {
        super(address, floors);
        this.businessType = businessType;
    }

    public String getBusinessType() {
        return businessType;
    }
}
