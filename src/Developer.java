public class Developer extends Employee{
    private int hoursWorked;

    public Developer(String name, double baseSalary, int hoursWorked) {
        super(name, baseSalary);
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + hoursWorked * 500;
    }

    public int getHoursWorked(){
        return hoursWorked;
    }
}
