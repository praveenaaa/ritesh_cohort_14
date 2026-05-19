package com.day2;

class FoodOrder {

	   
    public void orderFood(String item) {
        System.out.println("Order placed for: " + item);
    }

   
    public void orderFood(String item, int quantity) {
        System.out.println("Order placed for: " + quantity + " " + item + "(s).");
    }

   
    public void orderFood(String item, int quantity, String instruction) {
        System.out.println("Order placed for: " + quantity + " " + item + "(s) with instruction: " + instruction);
    }
}

public class RestaurantDemo {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder();

        order.orderFood("Pizza");                        
        order.orderFood("Burger", 2);                    
        order.orderFood("Pasta", 1, "Extra Cheese");      
    }
}