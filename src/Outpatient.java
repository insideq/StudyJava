public class Outpatient extends Patient{
    private String visitDate;

    public Outpatient(int id, String name, int age, String visitDate) {
        super(id, name, age);
        this.visitDate = visitDate;
    }

    public Outpatient(int id, String name, int age, String diagnosis, String visitDate) {
        super(id, name, age, diagnosis);
        this.visitDate = visitDate;
    }

    public String getVisitDate() {
        return visitDate;
    }
}
