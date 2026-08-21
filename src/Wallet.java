public class Wallet {

    private static final int MAX_TRANSACTIONS = 50;
    private Transaction[] history = new Transaction[MAX_TRANSACTIONS];

    public boolean addTransaction(double amount, String sender, String receiver){
         for (int i = 0; i < history.length; i++){
             if(history[i] == null){
                 history[i] = new Transaction(amount, sender, receiver);
                 return true;
             }
         }
         return false;
    }

    public static double getTotalSent(Transaction[] history, String sender){
        double totalSum = 0;
        for (Transaction transaction : history){
            if (transaction != null && transaction.getSender().equals(sender)){
                totalSum = totalSum + transaction.getAmount();
            }
        }
        return totalSum;
    }
}
