import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student("Иван", new int[]{2, 3, 3, 3});
        students[1] = new Student("Андрей", new int[]{5, 5, 5, 5, 5, 5, 5});
        students[2] = new Student("Анна", new int[]{4, 5, 4, 5, 4, 5, 5});
        students[3] = new Student("Елизавета", new int[]{3, 4, 3, 4, 5});
        students[4] = new Student("Николай", new int[]{2, 3, 4, 5, 1, 2});
        Course course = new Course("Математика", students);
        System.out.println("Курс: " + course.getTitle());
        for (Student student : students){
            System.out.println(student.getId() + " " + student.getName() + " Оценки: " +
                    String.join(", ", Arrays.toString(student.getGrades())));
        }

        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        while (running){
            System.out.println("""
                    Выберите пункт:
                    Пункт 1 — добавить оценку студенту (поиск по id).
                    Пункт 2 — вывести средний балл всех студентов.
                    Пункт 3 — найти студента с максимальным средним баллом.""");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Введите id студента: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    for (Student student : students){
                        if (student.getId() == id){
                            System.out.println("Студент: " + student.getName() + " Оценки: " +
                                    String.join(", ", Arrays.toString(student.getGrades())));
                            System.out.println("Введите кол-во оценок: ");
                            int length = scanner.nextInt();
                            scanner.nextLine();
                            int[] oldGrades = student.getGrades();
                            int[] newGrades = new int[student.getGrades().length + length];
                            for (int i = 0; i < oldGrades.length; i++) {
                                newGrades[i] = oldGrades[i];
                            }
                            System.out.println("Введите оценки: ");
                            for (int i = student.getGrades().length; i < student.getGrades().length + length; i++) {
                                newGrades[i] = scanner.nextInt();
                            }
                            scanner.nextLine();
                            student.setGrades(newGrades);
                            System.out.println("Обновленные оценки: " +
                                    Arrays.toString(student.getGrades()));
                        }
                    }
                    break;
                case 2:
                    System.out.println("Средний балл всех студентов: ");
                    Course.calculateAverage(students);
                    break;
                case 3:
                    Student bestStudent = null;
                    double maxAverage = 0;
                    for (Student student : students){
                        if (student != null) {
                            int[] grades = student.getGrades();
                            int sum = 0;
                            for (int grade : grades){
                                sum += grade;
                            }
                            double average = (double) sum / grades.length;

                            if (average > maxAverage){
                                maxAverage = average;
                                bestStudent = student;
                            }
                        }
                    }
                    if (bestStudent != null) {
                        System.out.printf("Лучший студент: %s (средний балл: %.2f)%n",
                                bestStudent.getName(), maxAverage);
                    }
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Некорректный ввод");
            }
        }
    }
}