package com.interface_demo;


//An interface is a blueprint of a class that 
//contains static constants and abstract methods. 

//Interfaces are used to achieve abstraction. 
//An interface contains only abstract methods 
//(methods without a body) and variables. 
//It cannot be instantiated, 
//similar to an abstract class, 
//and represents an IS-A relationship.

//Since Java 8, interfaces can include default 
//and static methods. 
//Since Java 9, 
//interfaces can also contain private methods.

interface BankAccount99 {
	void deposit(double amount) ;
	void withdraw(double amount);
}

//Second Interface
interface LoanServices99 {
	void applyLoan(double amount);
	void payEMI(double amount);
}

//Third Interface
interface KycVerification {
	void verifyPAN(String pan);
	void verifyAadhaar(String aadhaar);
}

//One class implementing all three interfaces
class Customer implements BankAccount99, LoanServices99, KycVerification {
	private String customerName;

	public Customer(String customerName) {
		this.customerName = customerName;
	}

//	BankAccount methods
	@Override
	public void deposit(double amount) {
		System.out.println(customerName + " deposited " + amount + " in bank account.");
	}

	@Override
	public void withdraw(double amount) {
		System.out.println(customerName + " withdrew " + amount + " from bank account.");
	}

	//LoanServices methods
	@Override
	public void applyLoan(double amount) {
		System.out.println(customerName + " applied for a loan of " + amount);
	}

	@Override
	public void payEMI(double amount) {
		System.out.println(customerName + " paid EMI of " + amount);
	}

	//KycVerification methods
	@Override
	public void verifyPAN(String pan) {
		System.out.println(customerName + " verified PAN: " + pan);
	}

	@Override
	public void verifyAadhaar(String aadhaar) {
		System.out.println(customerName + " verified Aadhaar: " + aadhaar);
	}
}

//Main Class
public class BankDemo99 {
	public static void main(String[] args) {

		
		
		Customer c1 = new Customer("mohit");

		//Banking operations
		c1.deposit(5000);
		c1.withdraw(2000);

		//Loan operations
		c1.applyLoan(100000);
		c1.payEMI(5000);

		//KYC operations
		c1.verifyPAN("ABCDE1234F");
		c1.verifyAadhaar("1234-5678-9012");
	}
}
