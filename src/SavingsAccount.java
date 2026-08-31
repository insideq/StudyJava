public class SavingsAccount extends Account{
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public void applyInterest(double rate){
        double interest = getBalance() * (rate / 100);
        setBalance(getBalance() + interest);
    }
}
