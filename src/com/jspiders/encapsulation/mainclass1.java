package com.jspiders.encapsulation;
class Account{
    private double balance;

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

public class mainclass1 {
    public static void main(String[] args) {
        System.out.println("program starts...");
        Account a1 = new Account();
        double balance = a1.getBalance();
        System.out.println("balance : "+balance);

        a1.setBalance(50000);
        balance = a1.getBalance();
        System.out.println("balance : "+balance);

        a1.setBalance(balance + 50000);
        balance = a1.getBalance();
        System.out.println("balance : "+balance);


        System.out.println("program ends...");
    }
}
