package com.exception;

import java.io.IOException;
import java.sql.SQLException;

class Parent99{    
	   void msg() {  
	    System.out.println("parent method");  
	  }    
	}    
	    
	public class Test9 extends Parent99  {    
	  void msg() {  
		  int a=10;
		  int b=5;
		  int c = a/b;//help
		  System.out.println(c);
	    System.out.println("child method");  
	  }    
	    
	  public static void main(String args[])  {    
	   Parent99 p = new Test9();    
	     
	   try {    
	   p.msg();    //child method 
	   }  
	   catch (Exception e){
		   
		   System.out.println("i m in exception");
	   }   
	  
	  }    
	}