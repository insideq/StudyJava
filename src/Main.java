public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[4];
        employees[0] = new Developer("Олег", 10500, 40);
        employees[1] = new Manager("Ирина", 9000, 15);
        employees[2] = new Intern("Павел", 4000, 4);
        employees[3] = new Developer("Никита", 9550, 20);

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] instanceof Manager) {
                employees[i] = new Manager(employees[i].getName(), 20000, ((Manager)employees[i]).getTeamSize());
            } else if (employees[i] instanceof Developer) {
                employees[i] = new Developer(employees[i].getName(), 15000, ((Developer)employees[i]).getHoursWorked());
            } else if (employees[i] instanceof Intern) {
                employees[i] = new Intern(employees[i].getName(), 5000, ((Intern)employees[i]).getGrade());
            }
        }

        System.out.println("Общая зарплата: " + SalaryUtils.calculateTotal(employees));
        SalaryUtils.printReport(employees);
    }
}