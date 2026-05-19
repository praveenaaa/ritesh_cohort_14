package com.collection;

import java.util.HashMap;
import java.util.Map;

public class IndianCricketTeamMapExample {

    public static void main(String[] args) {

       
        Map<Integer, String> players = new HashMap<>();

      
        players.put(18, "Virat Kohli");
        players.put(45, "Rohit Sharma");
        players.put(7,  "MS Dhoni");
        players.put(1,  "KL Rahul");
        players.put(63, "Hardik Pandya");

      
        System.out.println("Initial Indian Team: " + players);

       
        System.out.println("\nPlayer with Jersey 18: " + players.get(18));//v k 

      
        System.out.println("\nIs Jersey 7 in the team? " + players.containsKey(7));

       
        players.replace(1, "Shubman Gill");  
        System.out.println("\nAfter replacing Jersey 1: " + players);

       
        players.remove(63);
        System.out.println("\nAfter removing Jersey 63: " + players);

       
        System.out.println("\nTeam size: " + players.size());

      
        System.out.println("\nAll Jersey Numbers: " + players.keySet());

       
        System.out.println("All Players: " + players.values());

        
        System.out.println("\nAll Entries:");
        for (Map.Entry<Integer, String> entry : players.entrySet()) {
            System.out.println("Jersey: " + entry.getKey() + ", Player: " + entry.getValue());
        }

     
        System.out.println("\nIs the team empty? " + players.isEmpty());

       
        players.clear();
        System.out.println("\nAfter clearing, team: " + players);
    }
}