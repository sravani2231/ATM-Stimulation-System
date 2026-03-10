package com.ATM;
import java.util.Scanner;

public class Main {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Account account = new Account(12345, 1111, 5000);
	        ATM atm = new ATM(account);

	        System.out.print("Enter PIN: ");
	        int pin = sc.nextInt();

	        if(pin != account.getPin()){
	            System.out.println("Invalid PIN");
	            return;
	        }

	        while(true){

	            System.out.println("\n---- ATM MENU ----");
	            System.out.println("1 Check Balance");
	            System.out.println("2 Deposit");
	            System.out.println("3 Withdraw");
	            System.out.println("4 Transaction History");
	            System.out.println("5 Exit");

	            System.out.print("Enter choice: ");
	            int choice = sc.nextInt();

	            switch(choice){

	                case 1:
	                    atm.checkBalance();
	                    break;

	                case 2:
	                    System.out.print("Enter amount: ");
	                    atm.deposit(sc.nextDouble());
	                    break;

	                case 3:
	                    System.out.print("Enter amount: ");
	                    atm.withdraw(sc.nextDouble());
	                    break;

	                case 4:
	                    atm.showTransactions();
	                    break;

	                case 5:
	                    System.out.println("Thank you for using ATM");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice");
	            }
	        }
	    }

}
