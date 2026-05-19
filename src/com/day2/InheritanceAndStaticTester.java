package com.day2;

class Parent {

	public Parent(){
		System.out.println("Default Constructor - Parent");
	}

	 void marry() {
		System.out.println(" grand parent's decision ");
	}
	static {
		System.out.println("Static Block 1- Parent");
	}

}

class Child extends Parent{
	public Child(){

		System.out.println("Default Constructor - Child");
	}
	protected   void marry() {
		System.out.println(" child's  decision ");

	}

	static{
		System.out.println("Static Block1 - Child");
	}

}
class G_Child extends Child{
	public G_Child(){

		System.out.println("Default Constructor - GChild");
	}
	public  void marry() {
		System.out.println(" grand child's  decision ");

	}

	static{
		System.out.println("Static Block1 - gChild1");
	}
	
}

class InheritanceAndStaticTester {
	static{
		System.out.println("Static Block - InheritanceAndStaticTester");
	}
	public static void main(String[] args){
		


		Parent p1= new Child();
		p1.marry(); 

		Child c2 = new G_Child();
		c2.marry(); 

		Parent p2= new G_Child();
		p2.marry(); 


		

	}
}
