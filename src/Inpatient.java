public class Inpatient extends Patient{
    private int bedNumber;

    public Inpatient(int id, String name, int age, int bedNumber) {
        super(id, name, age);
        this.bedNumber = bedNumber;
    }

    public Inpatient(int id, String name, int age, String diagnosis, int bedNumber) {
        super(id, name, age, diagnosis);
        this.bedNumber = bedNumber;
    }

    public int getBedNumber() {
        return bedNumber;
    }
}
