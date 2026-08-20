public abstract class Pet implements Animal {
    private String ownerName;

    public Pet(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerName(){
        return ownerName;
    }
}
