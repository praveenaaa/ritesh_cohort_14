package com.day1_CONTROL_STATEMENT;

class OperatorExample{  

	public static void main(String args[]) {  
//		int x=10;  // local variable
//		System.out.println("value of x: "+ " ====> " + x++);//10
//		System.out.println(++x);//12  
//		System.out.println(x--);//12 ===>(11)  
//		System.out.println(--x);//10  

		// ======================================================
//		 int a=10;  
//		 int b=10;  
//		 System.out.println(a++ +  ++a);//10+12=22 value of a =12
//		 System.out.println(b++ + b++ + ++b);//10+11+13=34
//		 System.out.println(b + ++b); //13+14=27
//		 System.out.println(++b + b++ + --b + b-- );//15+15+15+15=60//14
//		 System.out.println(b);// 14
//		 System.out.println(b++);// 14==> 15
//		 System.out.println(++b+ b + --b);// 16+16+15=47
//		 System.out.println(b);// 15
//		 System.out.println(a+b);// 12+15=27
		//==============================================

//		 float a=10;
//		
//		    int  b=5;
//		    
//		   // char c =0;
//		    //c=a+b;
//		    //System.out.println(" value of c ==> "+ c);
//		 System.out.println(a+b);//15  //13 //
//		 System.out.println(a-b);//5  //7
//		 System.out.println(a*b);//50  30
//		 System.out.println(a/b);//2  3
//		 System.out.println(a%b);//0 1 

		//=============================================

//		System.out.println(10*10/5+3-1*4/2);  // 21

		//===========================================
		//left shift operator
//		 System.out.println(16<<2);//16*2^2=16*4=64 ==>16*4 =64
//		 System.out.println(8<<3);//8*2^3=8*8=64  ===> 8*8=64
//		 System.out.println(20<<2);//20*2^2=20*4=80  ===>20*4=80
//		 System.out.println(15<<4);//15*2^4=15*16=240===> 15*16=240
//		 System.out.println(12<<5);// 12*32=384
		//==================================================
		// right shift operator
//		 System.out.println(10>>2);//10/2^2=10/4=2  
//		 System.out.println(20>>2);//20/2^2=20/4=5  
//		 System.out.println(20>>3);//20/2^3=20/8=2  cte


		//===============================================
		//logical and and bitwise and
//		 int a=10;  
//		 int b=5;  
//		 int c=20;  
//		 System.out.println(a<b&&a<c);//false logical and
//		 System.out.println(a<b&a<c);//false & true= false  

		//=====================================================

//		 int a=10;  
//		 int b=5;  
//		 int c=20;  
//		 System.out.println(a<b&&a++<c);//false && not getting executed = false  
//		 System.out.println(a);//10 because second condition is not checked  
//		 System.out.println(a<b&a++<c&++a<b);//false & true = false  
//		 System.out.println(a);//12 because second condition is checked  

		//================================================================

//		 int a=10;  
//		 int b=5;  
//		 int c=20;  
//		 System.out.println(a>b||a<c);//true || no need to check = true  
//		 System.out.println(a>b|a<c);//true | true = true  
//		 //|| vs |  
//		 System.out.println(a>b||a++<c);//false || true = true  
//		 System.out.println(a);//10 because second condition is not checked  
//		 System.out.println(a>b|a++<c);//true | true = true  
//		 System.out.println(a);//11 because second condition is checked

		//===============================================================

//		 int a=3;  
//		 int b=5;  
//		 int min=(a<b)?a:b;  // ternary
//		 System.out.println(min);  

		//===============================================================

		//int a=10;  
		//int b=5;  
		//int min=(a<b)?a:b;  
		//System.out.println(min);  

		//==================================
//		 int a=10;  
//		 int b=20;  
//		 a+=4;//a=a+4 (a=10+4)  //14
//		 b-=4;//b=b-4 (b=20-4)  //16
//		 System.out.println(a);// 14  
//		 System.out.println(b); // 16

		//==========================================

//		 int a=10;  
//		 a+=3;//10+3  //13
//		 System.out.println(a);  
//		 a-=4;//13-4  =9
//		 System.out.println(a);  
//		 a*=2;//9*2  //18
//		 System.out.println(a);  
//		 a/=2;//18/2  //9
//		 System.out.println(a);

		//=================================

//		 double a=10;  
//		 char b=10;
//		 // b=a+b;
//		 b=(char)((a)+b);
//		 //b=b+a;
//		 b+=a;// b=b+a
//		 b+=a;// a+b
//		 System.out.println(b);
//		 a+=(a+b);//a=a+b internally so fine
//		 a+=a+b;
//		 //a=a+b;//Compile time error because 10+10=20 now int  
//		 System.out.println(a);

		//=====================================================

//		 short a=10;  
//		 short b=10;  
//		 a=(short) (a+b);//20 which is int now converted to short  
//		 System.out.println(a);  

		//=======================================================


	}
}  
