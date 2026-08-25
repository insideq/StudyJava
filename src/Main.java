import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        Notifier[] notifiers = new Notifier[2];
        notifiers[0] = new EmailNotifier("ema@email.com");
        notifiers[1] = new SmsNotifier("+73299588232");
        NotificationUtils.sendAll(notifiers, "Cообщение");
        while (running){
            System.out.println("Выберите тип уведомлений: 1 — Email, 2 — SMS 3 — Сколько всего отправлено");
            int choice = scanner.nextInt();
            scanner.nextLine();
            String message;
            switch (choice){
                case 1:
                    System.out.println("Введите email: ");
                    String email = scanner.nextLine();
                    if (!email.matches(".+@.+")){
                        System.out.println("Введите корректный email");
                        break;
                    }
                    EmailNotifier emailNotifier = new EmailNotifier(email);
                    System.out.println("Введите сообщение: ");
                    message = scanner.nextLine();
                    emailNotifier.send(message);
                    break;
                case 2:
                    System.out.println("Введите номер телефона: ");
                    String phone = scanner.nextLine();
                    if (!phone.matches("\\+?\\d+")){
                        System.out.println("Введите корректный номер");
                        break;
                    }
                    SmsNotifier smsNotifier = new SmsNotifier(phone);
                    System.out.println("Введите сообщение: ");
                    message = scanner.nextLine();
                    smsNotifier.send(message);
                    break;
                case 3:
                    System.out.println(NotificationService.totalMessages);
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }
}