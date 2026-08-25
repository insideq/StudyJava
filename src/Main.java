import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        String password;
        while (running){
            System.out.println("""
                    Выберите пункт:
                    Пункт 1 — ввод длины и генерация пароля.
                    Пункт 2 — ввод пароля и оценка его сложности.
                    Пункт 3 — ввод пароля и вывод его зашифрованной версии.""");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Введите кол-во символов:");
                    int length = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println(PasswordManager.generatePassword(length));
                    break;
                case 2:
                    System.out.println("Введите пароль: ");
                    password = scanner.nextLine();
                    System.out.println(PasswordManager.checkStrength(password));
                    break;
                case 3:
                    System.out.println("Введите пароль: ");
                    password = scanner.nextLine();
                    System.out.println(PasswordManager.encrypt(password));
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }
}