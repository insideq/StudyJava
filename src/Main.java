import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Account[] accounts = new Account[5];
        accounts[0] = new CheckingAccount("123945", 15000);
        accounts[1] = new CheckingAccount("55555", 55555);
        accounts[2] = new SavingsAccount("12345", 120);
        accounts[3] = new SavingsAccount("52432", 2500);
        accounts[4] = new SavingsAccount("51235", 50000);

        boolean running = true;
        Scanner scanner = new Scanner(System.in);
        while (running){
            System.out.println("""
                    Выберите пункт
                    Пункт 1 — снять деньги со счета.
                    Пункт 2 — перевести деньги между счетами.
                    Пункт 3 — показать все счета с их балансами.""");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Введите номер счета:");
                    String number = scanner.nextLine();
                    System.out.println("Введите сумму для снятия:");
                    double sum = scanner.nextInt();
                    scanner.nextLine();
                    boolean found = false;
                    for (Account account : accounts){
                        if (account != null && number.equals(account.getAccountNumber())){
                            found = true;
                            if (account.withdraw(sum)){
                                System.out.println("Снятие успешно. Новый баланс: " + account.getBalance());
                            } else {
                                System.out.println("Недостаточно средств");
                            }
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Аккаунта с таким номером нет");
                    }
                    break;
                case 2:
                    System.out.println("Введите номер счета снятия:");
                    String sender = scanner.nextLine();
                    System.out.println("Введите номер счета пополнения:");
                    String recipient = scanner.nextLine();
                    System.out.println("Введите сумму перевода:");
                    double amount = scanner.nextInt();
                    scanner.nextLine();
                    if (Bank.transfer(accounts, sender, recipient, amount)){
                        System.out.println("Перевод успешен");
                    } else {
                        System.out.println("Перевод не удался");
                    }
                    break;
                case 3:
                    for (Account account : accounts){
                        System.out.printf("Номер: %s Баланс: %.2f %n", account.getAccountNumber(), account.getBalance());
                    }
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }
}