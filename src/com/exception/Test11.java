package com.exception;

class Test11 {  
   
    void m() {  
        int a=50;  
        int b=a/0; //divide by zero throws ArithmeticException  
        System.out.println(b);
    }  
    
    void n() {  
        m(); 
    }  
     
    void p() {  
        try {  
            n(); 
        } catch (Exception e) {  
            System.out.println("exception handled"); // Exception is caught and handled here  
        }  
    }  
    public static void main(String args[]) {  
        Test11 obj = new Test11();  
        obj.p(); 
        
        System.out.println("rest of the code executed ...");  
    }  
}  