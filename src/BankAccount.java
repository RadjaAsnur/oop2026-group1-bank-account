public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;
    private double withdrawalLimit;

    private static int idGenerator = 1;

    public BankAccount() {
        this.accountId = idGenerator++;
        this.ownerName = "Unknown";
        this.balance = 0.0;
        this.withdrawalLimit =5000.0;
    }

    public BankAccount (String ownerName, double balance,
                        double withdrawalLimit) {
        this();
        if(ownerName != null && !ownerName.isBlank()) {
            this.ownerName = ownerName;
        }

        if(Double.isFinite(balance) && balance >= 0.0) {
            this.balance = balance;
        }

        if (Double.isFinite(withdrawalLimit) && withdrawalLimit >= 0) {
            this.withdrawalLimit = withdrawalLimit;
        }

    }

    public int getAccountId() {
        return accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public double getWithdrawalLimit() {
        return  withdrawalLimit;
    }
}


