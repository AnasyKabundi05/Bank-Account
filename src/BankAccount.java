public abstract class BankAccount {
    protected double balance;

    public BankAccount() {
        this.balance = 0;
    }

    public BankAccount(double balance){
        this.balance = balance;
    }


    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    public void withdraw(double value)
    {
        balance = balance - value;
        System.out.println("Withdrew: " + value);
    }

    public void deposit(double value)
    {
        balance += value;
        System.out.println("Deposited: " + value);
    }

    @Override
    public String toString() {
        return String.format("Current balance: %.2f\tSavings: %.2f", getBalance());
    }
}
