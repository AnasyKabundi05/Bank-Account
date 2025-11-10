import static javax.swing.JOptionPane.showMessageDialog;

public class SavingsAccount extends BankAccount{
    private double interest;

    public SavingsAccount(){
        super();
        this.interest = 0.1;
       }

    public SavingsAccount(double balance, double interest){
        super(balance);
        this.interest = interest;
    }

    public double getInterest(){
       return interest;
    }

    public void setInterest(double interest){
       this.interest = interest;
    }

    @Override
    public void deposit(double value) {
        double limit = 250_000;

        if(value < limit) {
            super.deposit(value);
        }

        System.out.println("Balance updated:" + balance);
    }


    @Override
    public String toString(){
       return String.format("Savings with Interest: %.2f\tDeposit: %.2f\tWithdraw: %.2f\t");
    }
}
