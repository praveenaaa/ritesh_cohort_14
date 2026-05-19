package com.exception;

//Java Program to demonstrate Multiple Catch Blocks  
public class Test7 {  
 public static void main(String[] args) {  
     try {  
    	 
    	 double a =10.0;
    	 double b =0.0;
    	double c ; 
         int[] numbers = {1, 2, 3}; // 0 1 2 
         System.out.println("Number: " + numbers[2]); // May throw ArrayIndexOutOfBoundsException  

          c = a/b; //help // May throw ArithmeticException  
         System.out.println(c);
     } 
     
    
     
     catch (ArithmeticException e) {  
         System.out.println("Division by zero is not allowed.");  
     } 
     catch (ArrayIndexOutOfBoundsException e) {  
         System.out.println("Caught ArrayIndexOutOfBoundsException=====");  
     } 
     
     catch (Exception e) {  
         System.out.println("Caught Exception: Some other exception occurred.");  
     } 
    
     System.out.println("Program continues after handling multiple exceptions.");  
     System.out.println("enjoy exception handling ");  
 }  
}  