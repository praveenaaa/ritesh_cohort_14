package com.inheritance;

//Encapsulation in Java is a process of wrapping code and data together into a single unit.
//Encapsulation helps to protect data and control access to it.
//It protects sensitive data from being access directly.
//It hides unnecessary data from the user of a class, 
//and only shows the functionality of a class.
//Changes can be made internally without affecting the external interface.
class ElectricityBill {
 
  private String customerName;
  private int unitsConsumed;
 
 
  public ElectricityBill(String customerName, int unitsConsumed) {
      this.customerName = customerName;
      this.unitsConsumed = unitsConsumed;
  } 


  public String getCustomerName() {
      return customerName;
  }

  public void setCustomerName(String customerName) {
      this.customerName = customerName;
  }

  public int getUnitsConsumed() {
      return unitsConsumed;
  }

  public void setUnitsConsumed(int unitsConsumed) {
      if (unitsConsumed >= 0) {
          this.unitsConsumed = unitsConsumed;
      } else {
          System.out.println("Invalid units!");
      }
  }

 
  public double calculateBill() {
      double total = 0;
      int units = unitsConsumed;

      if (units <= 100) {
          total = units * 5; // 5 per unit for first 100
      } else if (units <= 200) {
          total = (100 * 5) + (units - 100) * 7; // Next 100 units at 7
      } else if (units <= 300) {
          total = (100 * 5) + (100 * 7) + (units - 200) * 10; // Next 100 units at 10
      } else {
          total = (100 * 5) + (100 * 7) + (100 * 10) + (units - 300) * 12; // Above 300 at 12
      }

      return total;
  }
}

public class BillDemo {
  public static void main(String[] args) {
      ElectricityBill bill = new ElectricityBill("ibrahim", 350);

      System.out.println("Customer: " + bill.getCustomerName());
      System.out.println("Units Consumed: " + bill.getUnitsConsumed());
      System.out.println("Total Bill: " + bill.calculateBill());

     
      bill.setUnitsConsumed(180);
      System.out.println("\nAfter Update:");
      System.out.println("Units Consumed: " + bill.getUnitsConsumed());
      System.out.println("Updated Total Bill: " + bill.calculateBill());
  }
}