package com.day2;

class Student4{  
	int id;  
	String name;  
	int fee;
	String course_name;
	int cohort_id;

	Student4( ){
		System.out.println(" i m in no arg constructor");


	}
	Student4(int id ){
		System.out.println(" i m in one arg constructor");
		this.id=id;

	}
	Student4(int id , String name){
		System.out.println(" i m in 2 arg constructor");
		this.id=id;
		this.name=name;
	}
//	//
	Student4(int id , String name,int fee){
		System.out.println(" i m in 3 arg constructor");
		this.id=id;
		this.name=name;
		this.fee=fee;
	}
//
	Student4(int id , String name,int fee,String course_name){
		System.out.println(" i m in 4 arg constructor");
		this.id=id;
		this.name=name;
		this.fee=fee;
		this.course_name=course_name;
	}
	
	Student4(int id , String name,int fee,String course_name,int cohort_id ){
		System.out.println(" i m in 5 arg constructor");
		this.id=id;
		this.name=name;
		this.fee=fee;
		this.course_name=course_name;
		this.cohort_id=cohort_id;
	}

	public void display(){
		System.out.println(id+" "+name+" "+ fee+ "  "+course_name+ " "+cohort_id );


	}  

	public static void main(String args[]){
		Student4 s1 = new Student4();
		Student4 s2 = new Student4(222);
		Student4 s3 = new Student4(333,"kavitha");
		Student4 s4 = new Student4(111,"prem",1000);  
		Student4 s5 = new Student4(112,"adarsh",1000,"selenium-java");  
		Student4 s6 = new Student4(113,"mounika",2000,"selenium-java"); 
		Student4 s7 = new Student4(114,"teja",3000,"selenium-python",013); 
		s1.display();  
		s2.display();
		s3.display();
		s4.display();
		s5.display();
		s6.display();
		s7.display();
	}  
}  

