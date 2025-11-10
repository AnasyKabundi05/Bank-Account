import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //BankAccount a1 = new BankAccount(8000,17000);
        SavingsAccount s1 = new SavingsAccount(8000.0, 0.1);
        CurrentAccount c1 = new CurrentAccount(8000, 1);

        makeWithdrawl(s1);

        makeWithdrawl(c1);

       // s1.deposit(withdrawAmount);

        System.out.println(s1.toString());
        //System.out.println(c1.toString());
    }

    private static void makeNewBankAccount(BankAccount account)
    {

    }

    private static void makeWithdrawl(BankAccount account)
    {
        double withdrawAmount = Double.parseDouble(JOptionPane.showInputDialog("Please enter withdraw amount"));

        account.withdraw(withdrawAmount);

    }
}