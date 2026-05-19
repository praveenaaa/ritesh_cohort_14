package com.exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TestMultipleCatchBlock{ 
	static FileReader fr;
	public static void main(String args[]){  

		File file_path = new File("C:\\softwares\\example.txt");


		try{  
			fr = new FileReader(file_path);//help 
			double a[]=new double[5];  // size will be 5
			a[4]=30/0.0;//help
			System.out.println("value ==> "+ a[4]);//15.0

		}

		catch(ArithmeticException e )
		{
			System.out.println("arithmatic exception succesfully handled  ");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("array index out of bound exp");
		}  
		
		catch(FileNotFoundException e)
		{
			System.out.println("file not found exception");
		}  
		catch(Exception e)
		{
			System.out.println("some other exception occured ");
		}
		finally {
			System.out.println("i am in finally block");
			try {
				fr.close();
				System.out.println("file closed succesfully");
			} catch (IOException e) {
				
				e.printStackTrace();
			}
		}



		System.out.println("rest of the code...");  

		System.out.println("kaushik code ...");  

		System.out.println("bhagyasree code  ...");  
	}  
}    

