public class Manager extends Employee{

    private int teamSize;

    public Manager(String name, double baseSalary, int teamSize) {
        super(name, baseSalary);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + teamSize * 1000;
    }

    public int getTeamSize(){
        return teamSize;
    }
}
