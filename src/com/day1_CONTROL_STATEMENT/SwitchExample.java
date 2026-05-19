package com.day1_CONTROL_STATEMENT;

public class SwitchExample {  
public static void main(String[] args) {  

    char ch = 'b'; 
    char ch1 = 'C';  
    switch (ch){
          case 'a' :
          case 'A': System.out.println(ch); 
          break;
          case 'b': System.out.println(ch); 
         break; 
          case 'B': System.out.println(ch1); //b C b b 
          case 'c':
          case 'C': System.out.println(ch); 
          case 'd':
          case 'D': System.out.println(ch);
    }
    }  
}  
 
