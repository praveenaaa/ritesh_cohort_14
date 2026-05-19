package com.collection;

import java.util.*;

public class RemoveNthOccurrence {

   
    public static <E> boolean removeNthOccurrence(List<E> list, E item, int n) {
        int count = 0;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(item)) {
                count++;
                if (count == n) {  // Found nth occurrence
                    list.remove(i);
                    return true;   // successfully removed
                }
            }
        }
        return false;  // nth occurrence not found
    }

    public static void main(String[] args) {
        List<String> cart = new ArrayList<>();
        cart.add("Laptop");
        cart.add("Mobile");
        cart.add("Headphones");
        cart.add("Mobile");
        cart.add("Smartwatch");
        cart.add("Mobile");

        System.out.println("Original Cart: " + cart);

        // Remove 2nd occurrence of "Mobile"
        boolean removed = removeNthOccurrence(cart, "Mobile", 2);

        if (removed) {
            System.out.println("After removing 2nd Mobile: " + cart);
        } else {
            System.out.println("2nd occurrence not found!");
        }
    }
}