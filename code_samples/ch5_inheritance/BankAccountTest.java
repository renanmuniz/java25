package ch5_inheritance;

import java.util.ArrayList;
import java.util.List;

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount checkingAccount = new CheckingAccount("CHK123", 1000.0);
        BankAccount savingsAccount = new SavingsAccount("SAV456", 1000.0);

        IO.println("Checking Account Monthly Update: " + checkingAccount.calculateMonthlyUpdate());
        IO.println("Savings Account Monthly Update: " + savingsAccount.calculateMonthlyUpdate());

        List<BankAccount> accounts = new ArrayList<>();
        accounts.add(checkingAccount);
        accounts.add(savingsAccount);

        for (BankAccount account : accounts) {
            IO.println("Account Number: " + account.getAccountNumber() + ", Monthly Update: " + account.calculateMonthlyUpdate());
        }

        //IO.println(accounts.get(1).getInterestRate()); // This line will cause a compilation error since getInterestRate() is not defined in BankAccount.
        IO.println(((SavingsAccount) accounts.get(1)).getInterestRate()); // This line will work since we are casting to SavingsAccount.

        IO.println(accounts.get(0) instanceof SavingsAccount); //false
        IO.println(accounts.get(0) instanceof CheckingAccount); //true
        IO.println(accounts.get(0) instanceof BankAccount); //true

        IO.println(accounts.get(0).getClass().getSimpleName()); //CheckingAccount
        IO.println(accounts.get(1).getClass().getSimpleName()); //SavingsAccount
    }
}
