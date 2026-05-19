package com.day1_CONTROL_STATEMENT;





class OverloadingCalculation1{
	double c;
	int a ;
	int b;

	public   OverloadingCalculation1(){
		System.out.println(" i m in no arg constructor ");
	}
	public OverloadingCalculation1(int a,int b ){
		this.a=a;
		this.b=b;
		System.out.println(" i m in int int  2 arg constructor ");


	}
	public OverloadingCalculation1(int a , int b, double c ) {
		this.a=a;
		this.b=b;
		this.c=c;
		System.out.println(" i m in 3 arg int int double constructor ");


	}
	public OverloadingCalculation1(int a , int b, int c ) {
		this.a=a;
		this.b=b;
		this.c=c;
		System.out.println(" i m in 3 arg int int int constructor ");


	}
	 public OverloadingCalculation1(int a , int b, float c ) {
	 this.a=a;
	 this.b=b;
	 this.c=c;
	 System.out.println(" i m in 3 arg int int float constructor ");
	
	
	 }

	void sum(int a,int b){
		System.out.println(" i m in sum int int method ");
		c=a+b;
		System.out.println(c);


	}

	void sum(int a , float b ) {
		System.out.println("i m in int float method ");
		c=a+b;
		System.out.println(c);
	}
//
	 void  sum(char a , int b ) {
	 System.out.println(" i m in char int method ");
	 c=a+b;
	 System.out.println(c);
	 }
//	
	 void  sum(double a , float b ) {
	 System.out.println(" i m in double float  method ");
	 c=a+b;
	 System.out.println(c);
	 }
//	 void  sum(int a , double b ) {
//		 System.out.println(" i m in sum int double  method ");
//		 c=a+b;
//		 System.out.println(c);
//		 }
	 void  sum(char a , double b ) {
	 System.out.println(" i m in char a , double b  method ");
	 c=a+b;
	 System.out.println(c);
	 }
	 void  sum(double a , double b ) {
	 System.out.println(" i m in double double  method ");
	 c=a+b;
	 System.out.println(c);
	 }
	 void  sum(double a , double b,double c  ) {
	 System.out.println(" i m in double double  double method ");
	 c=a+b+c;
	 System.out.println(c);
	 }
	 
	 void  sum(int a , int b,float c  ) {
		 System.out.println(" i m in sum int int  float method ");
		 c=a+b+c;
		 System.out.println(c);
		 }
	
	public static void main(String args[]){  
		OverloadingCalculation1 obj=new OverloadingCalculation1();
		OverloadingCalculation1 obj1=new OverloadingCalculation1(10,20);
		OverloadingCalculation1 obj2=new OverloadingCalculation1(10,20,30);
		OverloadingCalculation1 obj3=new OverloadingCalculation1(10,20,30.0f);
		OverloadingCalculation1 obj4=new OverloadingCalculation1(10,20,30.0);
		obj1.sum(20,20);//40.0
		 obj1.sum(20,20.0);
		 obj1.sum('a', 10.0);
		 obj4.sum(10.0,10.0,10);
		 obj4.sum(10,20.0f,30.0f);



	}  
}  

