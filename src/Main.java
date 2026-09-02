import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Event[] events = new Event[5];
        events[0] = new Meeting("Собрание руководителей", "2026-09-01", new String[]{"Иван Иванов", "Наталья Мирная", "Илья Петров"});
        events[1] = new Reminder("Напоминание о встрече", "2026-10-05", "Всем быть на встрече обязательно");
        events[2] = new Reminder("Напоминание о встрече руководителей", "2026-08-31", "Всем руководителям явиться");
        events[3] = new Meeting("Онбординг", "2026-11-09", new String[]{"Андрей Николаев", "Степан Фомин"});
        events[4] = new Meeting("Встреча с HR", "2025-05-24", new String[]{"Наталья Эйчарова", "Максим Ольхов"});

        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        int choice;
        while (running){
            System.out.println("""
                    Выберите пункт:
                    1. Сортировка событий по названию
                    2. Сортировка событий по дате
                    3. Демонстрация полиморфизма
                    4. Получить события по дате
                    0. Выход из программы""");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("До сортировки:");
                    for (Event event : events){
                        System.out.printf("%s, %s%n", event.getName(), event.getDate());
                    }
                    Event[] sortedByName = Arrays.copyOf(events, events.length);
                    Arrays.sort(sortedByName, Comparator.comparing(Event::getName, Comparator.nullsLast(String::compareTo)));
                    System.out.println("\nПосле сортировки:");
                    for (Event event : sortedByName){
                        System.out.printf("%s, %s%n", event.getName(), event.getDate());
                    }
                    break;
                case 2:
                    System.out.println("До сортировки:");
                    for (Event event : events){
                        System.out.printf("%s, %s%n", event.getName(), event.getDate());
                    }
                    Event[] sortedByDate = Arrays.copyOf(events, events.length);
                    Arrays.sort(sortedByDate, Comparator.comparing(Event::getDate, Comparator.nullsLast(String::compareTo)));
                    System.out.println("\nПосле сортировки:");
                    for (Event event : sortedByDate){
                        System.out.printf("%s, %s%n", event.getName(), event.getDate());
                    }
                    break;
                case 3:
                    System.out.println("Проверка даты 2026-09-01:");
                    for (Event event : events){
                        if (event != null)
                            System.out.println(event.isOnDate("2026-09-01"));
                    }
                    break;
                case 4:
                    System.out.println("Введите дату:");
                    String date = scanner.nextLine();
                    Event[] eventsDate = Calendar.getEventsForDate(events, date);
                    for (Event event : eventsDate){
                        if (event != null){
                            System.out.printf("%s %s%n", event.getName(), event.getDate());
                        }
                        if (event == null){
                            System.out.println("На указанную дату событий нет");
                        }
                    }
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }
}