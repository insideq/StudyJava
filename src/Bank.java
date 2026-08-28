public class Bank {
    Account[] accounts = new Account[10];

    public static boolean transfer(Account[] accounts, String fromNumber, String toNumber, double amount){
        Account sender = null;
        Account recipient = null;
        for(Account account : accounts){
            if(account.getAccountNumber().equals(fromNumber)){
                sender = account;
                System.out.println("В цикле " + sender.getAccountNumber());
                break;
            } else {
                System.out.println("Отправителя с таким номером не существует");
            }
            if(account.getAccountNumber().equals(toNumber)){
                recipient = account;
                System.out.println("В цикле " + recipient.getAccountNumber());
                break;
            } else {
                System.out.println("Получателя с таким номером не существует");
            }
        }
        System.out.println("Вне цикла " + sender.getAccountNumber());
        System.out.println("Вне цикла " + recipient.getAccountNumber());
        if (sender.getBalance() > amount){
            sender.withdraw(amount);
            recipient.deposit(amount);
            return true;
        } else {
            System.out.println("У отправителя недостаточно средств");
            return false;
        }
    }
}
