public class CheckingAccount extends Account{
    public CheckingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public boolean withdraw(double amount){
        if (getBalance() - amount >= -500){
            setBalance(getBalance() - amount);
            return true;
        }
        return false;
    }
}
