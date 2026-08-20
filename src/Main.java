import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Меню");
            System.out.println("1 — ввод текста и вывод количества уникальных слов.");
            System.out.println("2 — ввод строки и проверка, является ли она палиндромом.");
            System.out.println("3 — ввод телефона и вывод его в отформатированном виде.");
            byte choice = scanner.nextByte();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    String text = scanner.nextLine();
                    System.out.println(TextAnalyzer.countUniqueWords(text));
                    break;
                case 2:
                    String line = scanner.nextLine();
                    if(TextAnalyzer.isPalindrome(line)){
                        System.out.println("Эта строка является палиндромом");
                    }
                    else {
                        System.out.println("Эта строка не палиндром");
                    }
                    break;
                case 3:
                    String phone = scanner.nextLine();
                    System.out.println(TextAnalyzer.formatPhone(phone));
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Некорретный выбор");
            }
        }
    }
}