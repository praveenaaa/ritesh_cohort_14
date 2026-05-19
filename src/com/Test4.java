package com;

class Parent {
	int x = 10;
}
class Child extends Parent {
	int x = 20;
	void display() {
		System.out.println(super.x + " " + x);
	}
}
public class Test4 {
	public static void main(String[] args) {
		Child obj = new Child();
		obj.display();
	}
}