package com.aggregation;

class Address {    
	 String city,state,country;    
	    
	  Address(String city, String state, String country) {    
	    this.city = city;    
	    this.state = state;    
	    this.country = country; 
		  System.out.println("We are in constructor");
	 }    
	}    
	
	class Emp99 {    
	    int id;    
	    String name;    
	    Address address;    
	    
	 public Emp99(int id, String name,Address address) {    
	    this.id = id;    
	    this.name = name;    
	    this.address=address;    
	 }    
	    
	 void display(){    
	  System.out.println(id+" "+name);    
	  System.out.println(address.city+"   "+address.state+" "+address.country);    
	 }    
	}  
	
	public class Emp{  
	 public static void main(String[] args) {    
	  Address address1=new Address("chennai","Tamilnadu","india");    
	  Address address2=new Address("bangalore","karnatka","india");
	  Address address3=new Address("mumbai","maharashtra","india");    
	  Emp99 e=new Emp99(111,"arun",address1);    
	  Emp99 e2=new Emp99(112,"santosh",address2);    
	  Emp99 e3=new Emp99(112,"nikhil",address3);     
	  e.display();    
	  e2.display();
	  e3.display();
	 }    
	}    
