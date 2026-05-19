package com.collection;

import java.util.ArrayList;

public class IRCTCApp {

   
    static class Ticket {
        int ticketId;
        String passengerName;
        String source;
        String destination;

        Ticket(int ticketId, String passengerName, String source, String destination) {
            this.ticketId = ticketId;
            this.passengerName = passengerName;
            this.source = source;
            this.destination = destination;
        }

        public String toString() {
            return "TicketID: " + ticketId +
                   ", Name: " + passengerName +
                   ", From: " + source +
                   ", To: " + destination;
        }
    }

   
  static   class IRCTCSystem {

       
        private ArrayList<Ticket> tickets = new ArrayList<>();

        private int ticketCounter = 1;
        private int totalSeats = 3; 
        private int bookedSeats = 0; 

       
        public void bookTicket(String name, String source, String destination) {

            if (bookedSeats >= totalSeats) {
                System.out.println(" Booking Failed: No seats available");
                return;
            }

            Ticket t = new Ticket(ticketCounter++, name, source, destination);
            tickets.add(t);
            bookedSeats++;

            System.out.println(" Ticket Booked: " + t);
            System.out.println("Seats Left: " + (totalSeats - bookedSeats));
        }

      
        public void cancelTicket(int ticketId) {

            boolean found = false;

            for (int i = 0; i < tickets.size(); i++) {
                if (tickets.get(i).ticketId == ticketId) {

                    System.out.println(" Ticket Cancelled: " + tickets.get(i));
                    tickets.remove(i);
                    bookedSeats--; 
                    found = true;

                    System.out.println("Seats Left: " + (totalSeats - bookedSeats));
                    break;
                }
            }

            if (!found) {
                System.out.println(" Ticket not found with ID: " + ticketId);
            }
        }

        
        public void viewTickets() {
            if (tickets.isEmpty()) {
                System.out.println("No tickets booked.");
                return;
            }

            System.out.println(" Booked Tickets:");
            for (Ticket t : tickets) {
                System.out.println(t);
            }
        }

       
        public void checkAvailability() {
            System.out.println("Available Seats: " + (totalSeats - bookedSeats));
        }
    }

    
    public static void main(String[] args) {

        IRCTCSystem irctc = new IRCTCSystem();

        
        irctc.checkAvailability();

        
        irctc.bookTicket("Pavan", "Chennai", "Bangalore");
        irctc.bookTicket("rohit", "Delhi", "Mumbai");
        irctc.bookTicket("monika", "chennai", "hyderabad");

       
        irctc.bookTicket("vaishnavi", "Hyderabad", "Chennai");

        
        irctc.viewTickets();

       
        irctc.cancelTicket(2);

      
        irctc.bookTicket("Sneha", "Hyderabad", "Chennai");

       
        irctc.viewTickets();
    }
}