package com.day1_CONTROL_STATEMENT;

public class Test99{
	public static void main(String args[]){
		int i1=0; 
		for(int i = 1; i <= 9; i++){ 
			if(i == 5) break; 
			System.out.println(i);
		//	System.out.println("final value " + i);
			
			++i  ;
			++i;
		}
		i1++;
		System.out.println("final value99====> " + i1); //1 4 7 1 // 
//1 2 3 4 	
		}
}