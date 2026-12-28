package ch5_inheritance;

public final class CheckingAccount extends BankAccount {

    private double maintenanceTax;
    private double interestRate;

    public CheckingAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
        this.interestRate = 0.0;
        this.maintenanceTax = 15.0;
    }

    @Override
    public double calculateMonthlyUpdate() {
        return (super.balance + (super.balance * interestRate)) - maintenanceTax;
    }
}