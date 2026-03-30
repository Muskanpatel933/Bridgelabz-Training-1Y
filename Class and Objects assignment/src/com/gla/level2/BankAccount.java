package com.gla.level2;

public class BankAccount {
    public String accountHolder;
    public int num;
    public double balance;

    public BankAccount(String accountHolder, int num, double balance){
        this.accountHolder = accountHolder;
        this.num = num;
        this.balance = balance;
    }
    public void DepositingMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Succesfully deposite" + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount <= balance) {
            balance -= amount;
            System.out.println("Succesfully withdraw" + amount);
        }else if (amount > balance) {
            System.out.println("Insufficient balance" + balance);
        }else{
            System.out.println("Invalid withdraw amount");
        }
    }
    public void displayBalance(){
        System.out.println("ACcount holder name" +accountHolder);
        System.out.println("cuurent balance " +balance);

    }
    public static void main(String[] args){
        BankAccount myAcc = new BankAccount("USER" , 2345, 11);
        myAcc.DepositingMoney(200);
        myAcc.withdraw(200);
        myAcc.displayBalance();

    }
}
