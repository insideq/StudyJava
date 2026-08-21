import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Transaction[] transactions = new Transaction[5];
        transactions[0] = new Transaction(1000, "Anton", "Henry");
        transactions[1] = new Transaction(1500, "Anton", "Harry");
        try { // чтобы было разное время
            Thread.sleep(30);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        transactions[2] = new Transaction(20000, "Татьяна", "Анатолий");
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        transactions[3] = new Transaction(15000, "Петр", "Harry");
        transactions[4] = new Transaction(5000, "Татьяна", "Anton");

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running){
            System.out.println("Выберите пункт: " +
                    "1. Сортировка по сумме транзакции. 2. Сортировка по времени " +
                    "3. Все транзакции конкретного получателя");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    Arrays.sort(transactions, Comparator.comparingDouble(Transaction::getAmount));
                    for (Transaction transaction : transactions){
                        System.out.printf("%s Amount: %.2f From: '%s' To: '%s' %n", transaction.getTxId(), transaction.getAmount(), transaction.getSender(), transaction.getReceiver());
                    }
                    break;
                case 2:
                    Arrays.sort(transactions, Comparator.comparing(Transaction::getTxId));
                    for (Transaction transaction : transactions){
                        System.out.printf("%s Amount: %.2f From: '%s' To: '%s' %n", transaction.getTxId(), transaction.getAmount(), transaction.getSender(), transaction.getReceiver());
                    }
                    break;
                case 3:
                    System.out.println("Введите имя получателя");
                    String receiver = scanner.nextLine();
                    for (Transaction transaction : transactions){
                        if (transaction.getReceiver().equals(receiver) && transaction != null){
                            System.out.printf("%s Amount: %.2f From: '%s' To: '%s' %n", transaction.getTxId(), transaction.getAmount(), transaction.getSender(), transaction.getReceiver());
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