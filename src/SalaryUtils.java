public class SalaryUtils {
    public static double calculateTotal(Employee[] employees){
        double count = 0;
        for (Employee employee : employees){
            if (employee != null){
                count = count + employee.calculateSalary();
            }
        }
        return count;
    }

    public static void printReport(Employee[] employees){
        String rowTemplate = "| %-20s | %-15s | %10s |%n";
        StringBuilder sb = new StringBuilder();
        sb.append("-------------------------------------------------------\n")
                .append(String.format(rowTemplate, "Имя", "Тип", "Зарплата"))
                .append("-------------------------------------------------------\n");
        for (Employee employee : employees){
            if (employee != null)
                sb.append(String.format(rowTemplate, employee.getName(), employee.getClass().getSimpleName(), String.format("%.2f", employee.calculateSalary())));
        }
        sb.append("-------------------------------------------------------\n");
        System.out.print(sb);
    }
}
