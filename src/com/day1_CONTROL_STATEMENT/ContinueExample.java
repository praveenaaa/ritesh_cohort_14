package com.day1_CONTROL_STATEMENT;

public class ContinueExample {
    public static void main(String[] args) {
        int i;

        for (i = 1; i <= 5; i++) {
            System.out.println("inside loop i value ===> " + i);

            if (i >= 3) {
            	 System.out.println("i am inside if statement");
                continue;
            }

            System.out.println("inside loop i1 value ===> " + i);
        }

        System.out.println(i);
    }
}
