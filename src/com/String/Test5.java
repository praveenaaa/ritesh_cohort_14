package com.String;

public class Test5{
	public static void main(String args[]){
		String 	s1="Hello";
		String 	s2="Hello";
		String teja = new String("Hello");
		String viswajeet = new String("Hellohello");
		System.out.println(s1 == s2);//true
		//System.out.println(s2 == s3);//false
//		System.out.println(s3 == s4);//f
//		System.out.println(s4 == s1);//false
		System.out.println(viswajeet = teja);//Hello
		//System.out.println(s4 == null);// 1. null pointer exception 2 .. will it print null ? 
	}
}