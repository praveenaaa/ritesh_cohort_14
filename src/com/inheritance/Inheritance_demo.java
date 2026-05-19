package com.inheritance;

//Parent class (Super class)
class BankAccount {
	String accountNumber;
	String holderName;

	public  BankAccount(String accountNumber, String holderName) {
		this.accountNumber = accountNumber;
		this.holderName = holderName;
	} 

	void displayDetails() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Account Holder: " + holderName);
	}
}

//Child class (Subclass)
class SavingAccount extends BankAccount {
	double interestRate;

	SavingAccount(String accountNumber, String holderName, double interestRate) {
		  // calling parent constructor
		super(accountNumber, holderName);
		this.interestRate = interestRate;
		
	}

	void displaySavingInfo() {
		displayDetails();  // inherited method
		System.out.println("Interest Rate: " + interestRate + "%");
	}
}

//Main class
public class Inheritance_demo {
	public static void main(String[] args) {
		SavingAccount sa = new SavingAccount("123456", "Pravin Singh", 4.5);
		sa.displaySavingInfo();
	}
}
