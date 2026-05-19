package com.collection;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class TreeMapDemo {

    public static void main(String[] args) {

      
        TreeMap<Integer, String> students = new TreeMap<>();

       
        students.put(103, "prachiti");
        students.put(101, "harini");
        students.put(105, "manisha");
        students.put(102, "aarti");

       
        System.out.println("Students List (Sorted by Roll No):");
        System.out.println(students);

        
        System.out.println("\nStudent with Roll No 102: " + students.get(102));

       
        System.out.println("Contains Roll No 105? " + students.containsKey(105));

       
        System.out.println("Contains student aarti? " + students.containsValue("aarti"));

      
        System.out.println("First Roll No: " + students.firstKey());
        System.out.println("Last Roll No: " + students.lastKey());

       
        System.out.println("Higher than 102: " + students.higherKey(102));
        System.out.println("Lower than 102: " + students.lowerKey(102));

      
        Set<Integer> rollNumbers = students.keySet();
        System.out.println("\nAll Roll Numbers:");
        for (Integer roll : rollNumbers) {
            System.out.println(roll);
        }

      
        System.out.println("\nAll Student Names:");
        for (String name : students.values()) {
            System.out.println(name);
        }

      
        System.out.println("\nStudent Details:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + ", Name: " + entry.getValue());
        }

       
        students.remove(103);
        System.out.println("\nAfter removing Roll No 103:");
        System.out.println(students);

      
        System.out.println("Total Students: " + students.size());

       
        System.out.println("TreeMap empty? " + students.isEmpty());

       
        students.clear();
        System.out.println("After clearing TreeMap: " + students);
       
        System.out.println("TreeMap empty? " + students.isEmpty());

    }
}