package com.collection;

import java.util.*;

public class ListDemo {
    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();

        cart.add("Laptop");//0
        cart.add("Mobile");//1
        cart.add("Headphones");//2
        cart.add("Mobile");//3

        System.out.println("Cart: " + cart);
        System.out.println("First item: " + cart.get(0));
      
        System.out.println("Index of Mobile: " + cart.indexOf("Mobile"));//1
        System.out.println("Last Index of Mobile: " + cart.lastIndexOf("Mobile"));//3
        System.out.println("Cart contains Laptop? " + cart.contains("laptop"));
        cart.remove("Mobile");
       // cart.
        System.out.println("Index of Mobile: " + cart.indexOf("Mobile"));//2
        System.out.println("After removal: " + cart);
    }
}