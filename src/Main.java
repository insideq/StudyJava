import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running){
            System.out.println("""
                    Выберите пункт:
                    Пункт 1 — добавление новой задачи (ввод описания, вызов addTask()).
                    Пункт 2 — завершение задачи (ввод id, вызов completeTask()).
                    Пункт 3 — вывод всех задач (вызов printAllTasks()).
                    """);
            int choise = scanner.nextInt();
            scanner.nextLine();
            switch (choise){
                case 1:
                    System.out.println("Введите описание: ");
                    String desc = scanner.nextLine();
                    TaskManager.addTask(desc);
                    break;
                case 2:
                    System.out.println("Введите id выполненной задачи: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    TaskManager.completeTask(id);
                    break;
                case 3:
                    TaskManager.printAllTasks();
                    break;
                default:
                    System.out.println("Неверный ввод");
            }

        }
    }
}