package ch5_inheritance;

public class BankAccount {
    private String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public final void deposit(double amount) {
        balance += amount;
    }

    public final void withdraw(double amount) {
        balance -= amount;
    }

    public final double getBalance() {
        return balance;
    }

    public final String getAccountNumber() {
        return accountNumber;
    }

    public double calculateMonthlyUpdate() {
        return 0;
    }
}
