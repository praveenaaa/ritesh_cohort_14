package com.day1_CONTROL_STATEMENT;

public class DoWhileExample {  
public static void main(String[] args) {  
    int i=1;  
    do{  
       // System.out.println(i);  
   i= i++ + i++ + i + --i + --i + i++ + ++i ; //1+2+3+2+1+1+3=13
  i++;
  // System.out.println(i);
  // System.out.println("after" +" " +  i);
    }while(i<=16); 
    
    System.out.println("final value " + i);// 14
}  
}  
