package com.exception;

class Test10 {

	// 1. final variable (cannot be changed once assigned)
	final int pi =22/7;//integer division


	// finalize() method (called by Garbage Collector before object is destroyed)
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize() method called before object is destroyed");
	}

	public void show() {
		try {
			int a = 5/0; // This will cause an exception
			System.out.println(a);
		} 

		catch (ArithmeticException e) {

			System.out.println("i m in arithmatic exception ");
		}
		finally {
			System.out.println("finally block always executes");
		}
	}

	public static void main(String[] args) {
		Test10 t1 = new Test10();
		Test10 t2 = new Test10();
		Test10 t3 = new Test10();
		
		Test10 t4 = new Test10();
		Test10 t5 = new Test10();
		Test10 t6 = new Test10();

			//t1.pi=20;
		System.out.println("Value of final variable x: " + t1.pi);//3 //20


		t1.show();

		// Making object eligible for GC
		t1 = null;
		t2=null;
		//t3=null;
		
		t4 = t3;
	//	t5=t4;
		//t6=t5;
		
		System.out.println("End of main method");

		System.gc();
		System.out.println("End of main method");

	}
	}

		


	