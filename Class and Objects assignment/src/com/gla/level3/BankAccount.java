package com.gla.level3;

public class BankAccount {
    public int num;
    protected String Holder;
    private double balance;

    public BankAccount(int num, String Holder, double balance) {
        this.num = num;
        this.Holder = Holder;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double newBalance) {
        if (newBalance >= 0.0 && newBalance <= 1000) {
            this.balance = newBalance;
        }
    }
}
class SavingsAccount extends BankAccount{

    public SavingsAccount(int num, String Holder, double balance) {
        super(  num, Holder, balance);
    }
    public void displayInfo(){
        System.out.println("Bank account number" +num);
        System.out.println("Bank account holder" +Holder);
        System.out.println("account balance" +getBalance());
    }
}
