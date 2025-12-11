package COREJAVA.CodeOfTheory.Constructor;

public class BankAccount {
    long accNo;
    String holderName;
    int balance;

    public BankAccount(long accNo, String holderName, int balance) {
        this.accNo = accNo;
        this.holderName = holderName;
        this.balance = balance;
    }

    public static void main(String[] args) {
        BankAccount b1= new BankAccount(20258753553L, "Sunita", 50000);
        BankAccount b2= new BankAccount(50100467646178L, "Dhiraj", 10000);
        System.out.println(b1.accNo);
        System.out.println(b1.balance);
    }
}
