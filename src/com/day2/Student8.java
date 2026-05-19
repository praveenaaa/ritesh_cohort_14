package com.day2;

class Student8{  
	int rollno;  
	String name;  
	String language;
	int fee;
	static String college ="dy patil engg college ";
//	    {System.out.println(rollno);
//	    System.out.println(name);
//	    System.out.println(college);
//	    };

	public Student8(int rollno,String name){  
		System.out.println(" i m in 2 arg constructor");
		this.rollno = rollno;  
		this.name = name;

	}  
	Student8(int r,String n,String l ){
		System.out.println(" ===i m in 3 arg constructor===");
		rollno = r;  
		name = n;
		language=l;

	}  

	Student8(int rollno,String name,String language,int fee ){
		System.out.println(" ===i m in 4 arg constructor===");
		this.rollno = rollno;  
		this.name = name;
		this.language=language;
		this.fee=fee;

	}  
	void display ()
	{
		System.out.println(rollno+" "+name+" "+college + " "+ language+ ""
			+ " " + fee);
		}  

	public static void main(String args[]){  
		Student8 s1 = new Student8(111,"ross");
		Student8 s2 = new Student8(222,"philip");  
		Student8 s3 = new Student8(333,"shreya1","java");  
		Student8 s4 = new Student8(333,"niti","java",5000);  

		s1.display();  // 111, ross , dy patil engg college,null,0
		s2.display();  //
		s3.display();
		s4.display();
	}  
}  

