package com.ATM;
import java.util.ArrayList;
public class ATM {
	private Account account;
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public ATM(Account account) {
        this.account = account;
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + account.getBalance());
    }

    public void deposit(double amount) {
        account.deposit(amount);
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("Deposit successful");
    }

    public void withdraw(double amount) {

        if(amount > account.getBalance()){
            System.out.println("Insufficient balance");
            return;
        }

        account.withdraw(amount);
        transactions.add(new Transaction("Withdraw", amount));
        System.out.println("Withdrawal successful");
    }

    public void showTransactions(){

        if(transactions.isEmpty()){
            System.out.println("No transactions yet");
            return;
        }

        for(Transaction t : transactions){
            System.out.println(t);
        }
    }

}
