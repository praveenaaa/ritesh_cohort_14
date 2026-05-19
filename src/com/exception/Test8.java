package com.exception;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Test8 {  
	public static void main(String[] args) {  
		try {  
			// Code that may throw multiple exceptions  
			int[] numbers = {1, 2, 3};  
			System.out.println(numbers[2]); // May throw ArrayIndexOutOfBoundsException  

			String str = "123";  
			int num = Integer.parseInt(str); // May throw NumberFormatException  
			System.out.println(num);
			FileReader file = new FileReader("C:\\softwares\\example.txt"); // May throw FileNotFoundException  

		} 




		//		catch (ArrayIndexOutOfBoundsException e) {  
		//			System.out.println("Error: Array index is out of bounds.");  
		//		} catch (NumberFormatException e) {  
		//			System.out.println("Error: Invalid number format.");  
		//} 
		catch (FileNotFoundException e) {  
			System.out.println("Error: File not found.");  
		} 
		//		
		//		catch (Exception e) {  
		//			System.out.println("Error: An unexpected exception occurred.");  
		//		}
		finally {  
			System.out.println("close datbase connection . finally block always executes ");  
		}  




		System.out.println("Program continues after handling exceptions...");  
		System.out.println("enjoy ur 3 days holiday "); 


	}  
}  