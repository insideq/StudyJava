public final class Transaction {
    private final String txId;
    private final double amount;
    private final String sender;
    private final String receiver;

    public Transaction(double amount, String sender, String receiver) {
        this.amount = amount;
        this.sender = sender;
        this.receiver = receiver;
        this.txId = "TX" + System.currentTimeMillis();
    }

    public String getTxId() {
        return txId;
    }

    public double getAmount(){
        return amount;
    }

    public String getSender(){
        return sender;
    }

    public String getReceiver(){
        return receiver;

    }
}
