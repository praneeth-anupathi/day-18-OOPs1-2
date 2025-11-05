package com.codegnan.OOPsBasic;

public class BankApp {

		    public static void main(String[] args) {

		        // Create first account
		        BankAccount acc1 = new BankAccount();
		        acc1.createAccount();
		        acc1.deposit(1000);
		        acc1.withdraw(500);
		        acc1.displayAccountInfo();

		        // Create second account
		        BankAccount acc2 = new BankAccount();
		        acc2.createAccount();
		        acc2.deposit(2000);
		        acc2.withdraw(1500);
		        acc2.displayAccountInfo();
		    }
		}



