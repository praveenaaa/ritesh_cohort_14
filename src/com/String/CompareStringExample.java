package com.String;

public class CompareStringExample {  
    public static void main(String[] args) {  
        String str1 = "Hello";   
        String str2 = "hello";
        String str3=null;
        String str4=""; 
        String str5="Helloworld";
//        System.out.println(str1==str2);//true
//        System.out.println("Equal? " + str1.equals(str2)); //true 
        System.out.println("CompareTo result: " + str1.compareTo(str2));
        
        System.out.println("CompareTo result: " + str1.compareTo(str4)); 
        System.out.println("CompareTo result: " + str5.compareTo(str4));
        System.out.println("CompareTo result: " + str1.compareTo(str3));
    }  
}  