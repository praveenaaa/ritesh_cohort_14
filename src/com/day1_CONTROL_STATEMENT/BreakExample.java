package com.day1_CONTROL_STATEMENT;

public class BreakExample {  
	public static void main(String[] args) {  
		int i;
		for( i=1;i<=10;i++){  
		
			if(i==3){
			
				System.out.println(i); //3
				continue;  
			}  
		  
		} 
	
		System.out.println("line 16 value of i is "+ ++i); //123
		System.out.println("final value of i ===> " + ++i); //133
	}  
} 

