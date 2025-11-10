public class CurrentAccount extends BankAccount{

    private double currentInterest;

    public CurrentAccount(){
        super();
        this.currentInterest = 0.02;
    }

    public CurrentAccount(double balance, double currentInterest){
        super(balance);
        this.currentInterest = currentInterest;
    }


    public double getCurrentInterest() {
        return currentInterest;
    }

    public void setCurrentInterest(double currentInterest) {
        this.currentInterest = currentInterest;
    }

    @Override
    public String toString(){
        return String.format("Current Account Balance: %.2f\tDeposit Amount: %.2f\t", balance, currentInterest);
    }

}