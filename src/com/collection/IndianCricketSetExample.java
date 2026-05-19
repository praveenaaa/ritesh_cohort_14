package com.collection;

import java.util.*;

public class IndianCricketSetExample {
    public static void main(String[] args) {

      
        Set<String> teamIndia = new HashSet<>();

      
        teamIndia.add("Rohit Sharma");
        teamIndia.add("Virat Kohli");
        teamIndia.add("Jasprit Bumrah");
        teamIndia.add("Ravindra Jadeja"); 
        teamIndia.add("Hardik pandya ");
        teamIndia.add("Smrithi mandhana");
        teamIndia.add("Rohit Sharma");
        System.out.println("Initial Team India: " + teamIndia);

       
        System.out.println("Team Size: " + teamIndia.size());//6 

        
        System.out.println("Is Virat in the team? " + teamIndia.contains("virat Kohli"));

       
        Set<String> newPlayers = new HashSet<>();
        newPlayers.add("Shubman Gill");
        newPlayers.add("Surya kumar yadav");

        teamIndia.addAll(newPlayers);//8
        System.out.println("After adding new players: " + teamIndia);

        
        teamIndia.remove("Shubman Gill");
        System.out.println("After removing : " + teamIndia);

       
        System.out.println("Does team contain all new players? " 
                + teamIndia.containsAll(newPlayers));

      
        Set<String> batsmen = new HashSet<>();
        batsmen.add("Rohit Sharma");
        batsmen.add("Virat Kohli");
        batsmen.add("Shubman Gill");

        Set<String> copyTeam = new HashSet<>(teamIndia);
        copyTeam.retainAll(batsmen);
        System.out.println("Only batsmen retained: " + copyTeam);

      
        teamIndia.removeAll(newPlayers);
        System.out.println("After removing new players: " + teamIndia);

       

        System.out.println("\nIterating using for-each:");
        for (String player : teamIndia) {
            System.out.println(player);
        }

        System.out.println("\nIterating using Iterator:");
        Iterator<String> iterator = teamIndia.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("\nIterating using forEach():");
        teamIndia.forEach(System.out::println);

       
        System.out.println("\nIs team empty? " + teamIndia.isEmpty());

       
        teamIndia.clear();
        System.out.println("After clearing team: " + teamIndia);
        System.out.println("Is team empty now? " + teamIndia.isEmpty());
    }
}