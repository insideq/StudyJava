public class Intern extends Employee{
    private int grade;

    public Intern(String name, double baseSalary, int grade) {
        super(name, baseSalary);
        this.grade = grade;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * (0.5 + grade * 0.1);
    }

    public int getGrade(){
        return grade;
    }
}
