package com.experiment;

class Base{
	static {
		System.out.println(" i m in base class  static block1 ");
	}
	
	static {
		System.out.println("i m base class  static block2 ");
	}
	static int value = 0;
	Base(){
		System.out.println("i m in base class constructor");
		addValue();
	}
	
	
	 static void addValue(){
		System.out.println("i m in base class ADD VALUE METHOD ");
		value += 10;//10
	}
	double getValue(){
		return value;
	}
}
class Derived extends Base{
	static {
		System.out.println(" i m in derived static block ");
	}
	Derived(){
		
		System.out.println("i m in derived class constructor");
		addValue();
	}
	protected static void addValue(){
		System.out.println("i m in derived class ADD VALUE METHOD ");
		value +=  30;// 10+30=40
	}
}
class Derived99 extends Derived{
	
	static {
		System.out.println(" i m in derived99 static block ");
	}
	Derived99(){
		System.out.println("i m in derived99 class constructor");
		addValue();
	}
	public static void addValue(){
		System.out.println("i m in derived99 class ADD VALUE METHOD ");
		value +=  40;// 40+40=80.0
	}
}
public class Test3{
	static {
		System.out.println(" i m in test 3 static block ");
	}

	public static void main(String[] args){
				
		Base b = new Derived99();//heap area 
		System.out.println(b.getValue());
	}
}