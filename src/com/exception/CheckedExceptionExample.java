package com.exception;

import java.io.File;  
import java.io.FileReader;  
import java.io.IOException;  
  
public class CheckedExceptionExample { 
	static File file;
	static FileReader fr;
    public static void main(String[] args) {  
        try {  
             file = new File("C:\\softwares\\example99.txt"); //help 
            
          
             fr = new FileReader(file); // May throw IOException  
            System.out.println("File opened successfully.");  
           
        } 
        
        catch (IOException e) {  
            System.out.println("An IOException occurred: " + e.getMessage());  
        }  
        
        finally {
        	System.out.println("i m in finally block ");
        	  try {
				fr.close();
				System.out.println("file closed");
			  } catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			  } 
        }
    }  
}  
