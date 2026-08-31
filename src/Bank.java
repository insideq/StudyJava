public class Bank {
    Account[] accounts = new Account[10];

    public static boolean transfer(Account[] accounts, String fromNumber, String toNumber, double amount){
        Account sender = null;
        Account recipient = null;
        for(Account account : accounts){
            if(account != null && account.getAccountNumber().equals(fromNumber)){
                sender = account;
                break;
            }
        }
        if (sender == null){
            System.out.println("Отправителя с таким номером не существует");
            return false;
        }
        for (Account account : accounts) {
            if(account != null && account.getAccountNumber().equals(toNumber)){
                recipient = account;
                break;
            }
        }
        if (recipient == null){
            System.out.println("Получателя с таким номером не существует");
            return false;
        }
        if (sender.withdraw(amount)){
            recipient.deposit(amount);
            return true;
        } else {
            System.out.println("У отправителя недостаточно средств");
            return false;
        }
    }
}
