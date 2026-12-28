package ch5_inheritance;

public final class SavingsAccount extends BankAccount {

    private double maintenanceTax;
    private double interestRate;

    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
        this.interestRate = 0.1;
        this.maintenanceTax = 0.0;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public double calculateMonthlyUpdate() {
        return (super.balance + (super.balance * interestRate)) - maintenanceTax;
    }
}