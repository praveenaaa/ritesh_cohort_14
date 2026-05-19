package com.collection;

import java.util.HashMap;
import java.util.Map;

class Player {
    private String playerName;
    private String role;
    private int totalRuns;
    private int hundreds;
    private int fifties;
    private int matchesPlayed;
    private String spouseName;
    private String state;
    private String iplTeam;

   
    public Player(String playerName, String role, int totalRuns, int hundreds, int fifties, int matchesPlayed, String spouseName, String state, String iplTeam) {
        this.playerName = playerName;
        this.role = role;
        this.totalRuns = totalRuns;
        this.hundreds = hundreds;
        this.fifties = fifties;
        this.matchesPlayed = matchesPlayed;
        this.spouseName = spouseName;
        this.state = state;
        this.iplTeam = iplTeam;
    }

   
    @Override
    public String toString() {
        return playerName + " - " + role +
               ", Runs: " + totalRuns +
               ", Hundreds: " + hundreds +
               ", Fifties: " + fifties +
               ", Matches: " + matchesPlayed +
               ", State: " + state +
               ", IPL Team: " + iplTeam +
               ", Spouse: " + (spouseName != null ? spouseName : "None");
    }
}

public class Another_map_example {
    public static void main(String[] args) {
       
        Map<Integer, Player> menCricketTeam = new HashMap<>();
        menCricketTeam.put(45, new Player("Rohit Sharma", "Captain", 9376, 29, 45, 243, "Ritika Sajdeh", "Maharashtra", "Mumbai Indians"));
        menCricketTeam.put(33, new Player("Hardik Pandya", "Vice-Captain", 1585, 0, 4, 77, "Natasa Stankovic", "Gujarat", "Gujarat Titans"));
        menCricketTeam.put(19, new Player("Virat Kohli", "Senior Batsman", 12898, 46, 65, 274, "Anushka Sharma", "Delhi", "Royal Challengers Bangalore"));
        menCricketTeam.put(93, new Player("Jasprit Bumrah", "Lead Bowler", 73, 0, 0, 79, "Sanjana Ganesan", "Gujarat", "Mumbai Indians"));
        menCricketTeam.put(77, new Player("Shubman Gill", "Opener", 1917, 5, 9, 35, null, "Punjab", "Gujarat Titans"));

       
        Map<Integer, Player> womenCricketTeam = new HashMap<>();
        womenCricketTeam.put(7, new Player("Harmanpreet Kaur", "Captain", 3322, 5, 17, 132, null, "Punjab", "Mumbai Indians Women"));
        womenCricketTeam.put(18, new Player("Smriti Mandhana", "Vice-Captain", 3073, 5, 25, 94, null, "Maharashtra", "Royal Challengers Bangalore Women"));
        womenCricketTeam.put(30, new Player("Shafali Verma", "Opener", 1020, 0, 4, 51, null, "Haryana", "Delhi Capitals Women"));
        womenCricketTeam.put(6, new Player("Deepti Sharma", "All-rounder", 1891, 1, 11, 96, null, "Uttar Pradesh", "UP Warriorz"));
        womenCricketTeam.put(5, new Player("Jemimah Rodrigues", "Middle-order Batsman", 1547, 0, 9, 80, null, "Maharashtra", "Delhi Capitals Women"));

       
        if (menCricketTeam.isEmpty() || womenCricketTeam.isEmpty()) {
            System.out.println("Error: One of the teams is empty. Cannot proceed with merging.");
            return;
        }

       
        for (Integer jerseyNumber : womenCricketTeam.keySet()) {
            if (menCricketTeam.containsKey(jerseyNumber)) {
                System.out.println("Error: Duplicate jersey number found - " + jerseyNumber + ". Cannot merge teams.");
                return;
            }
        }

       
        Map<Integer, Player> combinedTeam = new HashMap<>(menCricketTeam);
        combinedTeam.putAll(womenCricketTeam);
        System.out.println("Teams successfully merged!");

       
        System.out.println("\nCombined Indian Cricket Team:");
        for (Map.Entry<Integer, Player> entry : combinedTeam.entrySet()) {
            System.out.println("Jersey Number " + entry.getKey() + ": " + entry.getValue());
        }

       
        int newJerseyNumber = 19;
        if (!combinedTeam.containsKey(newJerseyNumber)) {
            combinedTeam.put(newJerseyNumber, new Player("New Player", "Reserve", 0, 0, 0, 0, null, "Unknown", "None"));
            System.out.println("\nAdded new player at jersey number " + newJerseyNumber);
        } else {
            System.out.println("\nJersey number " + newJerseyNumber + " already exists. Choose a different jersey number.");
        }

       
        System.out.println("\nUpdated Combined Indian Cricket Team:");
        for (Map.Entry<Integer, Player> entry : combinedTeam.entrySet()) {
            System.out.println("Jersey Number " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
