package com.exception;

class Person{
    public void talk() {
    int a =330;
    int b=0;
    double c=a/b;// help 
    System.out.println(c);
    System.out.println("in meeting please ask your doubts ");
    }
}
public class Test6{
    public static void main(String args[]){
        Person p=new Person() ;
        try{
                p.talk();//help
        }
        catch(NullPointerException e){
                System.out.println("There is a NullPointerException. ");
        }
        
        catch(ArithmeticException e){ 
            System.out.println("There is an arithmatic exception  ");
    }
        catch(Exception e){
                System.out.println("There is an Exception. ");
        }
        System.out.println("Everything went fine. ");
    }
}
