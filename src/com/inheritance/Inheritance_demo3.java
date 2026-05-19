package com.inheritance;

class Animal{  
 protected static void eat(){
		System.out.println("animal is eating...");
		
	}  
}  
class Dog extends Animal{ 
	protected static  void eat(){
		System.out.println("dog  is eating...");
		
	}  
	void bark(){System.out.println("barking...");}  
}  
class BabyDog extends Dog{  
	
  static public void eat(){
		System.out.println("baby dog  is eating...");
		
	}  
	void weep(){System.out.println("weeping...");}  
}  
public class Inheritance_demo3{  
	public static void main(String args[]){  
		Dog d=new BabyDog();  
		//d.weep();  
		//d.bark();  
		d.eat();  
	}}  