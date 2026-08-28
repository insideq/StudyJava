public class SavingsAccount extends Account{
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    public void applyInterest(double rate){
        rate = rate / 100;
        setBalance(getBalance() * rate);
    }
}
