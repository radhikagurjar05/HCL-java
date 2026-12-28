public class Bank {
    private int accountNo;
    private String holderName;
    private double balance;

    public Bank(int accountNo, String holderName, double balance) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public static void main(String[] args) {
        Bank account = new Bank(1001, "John Doe", 5000.0);
        account.deposit(1000.0);
        account.withdraw(500.0);

        System.out.println("Account No: " + account.getAccountNo());
        System.out.println("Holder Name: " + account.getHolderName());
        System.out.println("Balance: " + account.getBalance());
    }
}
