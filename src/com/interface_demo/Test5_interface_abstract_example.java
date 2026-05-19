package com.interface_demo;

interface A{  
	void a();
	void b();  
	void c();  
	void d();  
}  

abstract class B implements A{  
	public B() {
		System.out.println("i m in b class constructor ");
	}
	public void c(){
		System.out.println("I am c");
		}  
}  

abstract class M extends B{  
	public M() {
		System.out.println("i m in M class constructor ");
	}
	public void a(){System.out.println("I am a");}  
	public void b(){System.out.println("I am b");}  
	//public void d(){System.out.println("I am d");}  
}

class Z extends M {
	public Z () {
		System.out.println("i m in Z class constructor ");
	}
	public void d(){System.out.println("I am d");}  
}
public class Test5_interface_abstract_example {
	public static void main(String args[]){  
		A a=new Z();  

		a.a();  
		a.b();  
		a.c();  
		a.d();  
	}}  