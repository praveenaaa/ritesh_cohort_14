package com.collection;

import java.util.*;

public class ShoppingCartExample {
    public static void main(String[] args) {

        // Create a List using ArrayList implementation
        List<String> cart = new ArrayList<>();

       
        cart.add("Laptop");//0
        cart.add("Smartphone");//1
        cart.add("Headphones");//2
        cart.add("Smartwatch");//3
        cart.add("Tablet");//4

       
        cart.add(2, "Powerbank");

       
        System.out.println(" Cart Items: " + cart);

       
        System.out.println("Item at index 1: " + cart.get(1));

       
        cart.set(3, "Wireless Headphones");
        System.out.println("After replacing item at index 3: " + cart);

       
        cart.remove(4);
        System.out.println("After removing index 4: " + cart);

       
        cart.remove("powerbank");
        System.out.println("After removing 'Powerbank': " + cart);

       
        System.out.println("Contains Laptop? " + cart.contains("Laptop"));

       
        System.out.println("Total items in cart: " + cart.size());

       
        System.out.println("Iterating using for-each:");
        for (String item : cart) {
            System.out.println(" ===> " + item);
        }

       
        System.out.println("Iterating using Iterator:");
        Iterator<String> it = cart.iterator();
        while (it.hasNext()) {
            System.out.println( it.next());
        }

       
        List<String> offers = new ArrayList<>();
        offers.add("Charger");
        offers.add("USB Cable");
        cart.addAll(offers);
        System.out.println("After addAll(): " + cart);

       
        System.out.println("Is cart empty? " + cart.isEmpty());

       
        System.out.println("Index of Laptop: " + cart.indexOf("Laptop"));

     
        cart.add("Laptop");
        System.out.println("After adding duplicate Laptop: " + cart);
        System.out.println("Last index of Laptop: " + cart.lastIndexOf("Laptop"));

       
        List<String> subCart = cart.subList(1, 4);
        System.out.println("Sublist (1–4): " + subCart);

       
        Object[] cartArray = cart.toArray();
        System.out.println("Cart as Array: " + Arrays.toString(cartArray));

       
        cart.clear();
        System.out.println("After clear(), cart: " + cart);
        System.out.println("Is cart empty now? " + cart.isEmpty());
    }
}