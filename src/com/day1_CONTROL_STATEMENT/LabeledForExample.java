package com.day1_CONTROL_STATEMENT;

public class LabeledForExample {  
public static void main(String[] args) {  
   kavitha:  
        for(int i=1;i<=3;i++){  
            adarsh:  
                for(int j=1;j<=3;j++){  
                    if(i==2&&j==2){  
                        break kavitha;  
                    }  
                    System.out.println(i+" "+j);  
                }  
        }  
}  
}  
