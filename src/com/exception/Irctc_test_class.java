package com.exception;

@SuppressWarnings("serial")

class TicketNotConfirmedException extends Exception {
 public TicketNotConfirmedException(String message) {
     super(message);
 }
}


class Ticket {
 private String passengerName;
 private String status;

 public Ticket(String passengerName, String status) {
     this.passengerName = passengerName;
     this.status = status;
 }

 
 public void makePayment() throws TicketNotConfirmedException {
     if (status.equalsIgnoreCase("Confirmed")) {
         System.out.println("Payment successful for " + passengerName + " ticket.");
     } else {
         throw new TicketNotConfirmedException(
             "Payment can only be made when the ticket is confirmed. Current status: " + status + "."
         );
     }
 }
}

//Test Class
public class Irctc_test_class {
 public static void main(String[] args) {

     Ticket confirmedTicket = new Ticket("Bhagyalaxmi", "confirmed");
     Ticket waitingTicket = new Ticket("Ibrahim", "Waiting");

     try {
         confirmedTicket.makePayment();   // Should succeed
         waitingTicket.makePayment();     // Should throw exception
     }
     catch (TicketNotConfirmedException e) {
         System.out.println("Caught an exception: " + e.getMessage());
     }
 }
}
