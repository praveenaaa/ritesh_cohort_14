package com.interface_demo;

//Abstraction is a process of hiding the implementation 
//details
//and showing only functionality to the user.

//Abstraction lets you focus on what the object
//does instead of how it does it.

//There are two ways to achieve abstraction in java
//Abstract class (0 to 100%)
//Interface (100%)
abstract class Bank{    

	abstract int getRateOfInterest() ;

	abstract void collecting_500rs_notes();

	abstract void collecting_1000rs_notes();



	abstract void open_account();

	void close_account(){
		System.out.println("close bank account by rbi ");
	};

	public Bank(){
		System.out.println(" bank constructor ");
	} // why

}    
class SBI extends Bank{    
	int getRateOfInterest() {
		return 7;
	};

	void collecting_500rs_notes() {
		System.out.println(" sbi collecting 500rs note ");
	};

	void collecting_1000rs_notes() {
		System.out.println(" sbi collecting 1000rs note ");
	};

	void open_account(){
		System.out.println("open sbi account");
	}
	protected void close_account(){
		System.out.println("close account by sbi ");
	};
}    
class PNB extends Bank{    
	int getRateOfInterest(){
		return 8;
	}
	void open_account(){
		System.out.println("open pnb account");
	}
	void collecting_500rs_notes() {
		System.out.println(" pnb collecting 500rs note ");
	};

	void collecting_1000rs_notes() {
		System.out.println(" pnb collecting 1000rs note ");
	};

}    

class TestBank{    
	public static void main(String args[]){    
		Bank b ;
		b=new SBI();  
		System.out.println("Rate of Interest is: "+b.getRateOfInterest()+" %");    
		b.collecting_500rs_notes();
		b.collecting_1000rs_notes();
		b.close_account();
		b.open_account();

		b=new PNB();  
		System.out.println("Rate of Interest is: "+b.getRateOfInterest()+" %");
		b.close_account();
	}}  