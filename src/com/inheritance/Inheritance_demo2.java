package com.inheritance;

//Base (Parent) class
class BankAccount99 {
 protected String accountNumber;
 protected String holderName;
 protected double balance;

 public BankAccount99(String accountNumber, String holderName, double openingBalance) {
     this.accountNumber = accountNumber;
     this.holderName = holderName;
     this.balance = openingBalance;
 }

 public void deposit(double amount) {
     if (amount <= 0) {
         System.out.println("Deposit amount must be positive.");
         return;
     }
     balance += amount;
     System.out.println(getType() + " | Deposited: " + amount + " | New Balance: " + balance);
 }

 // Overridden by subclasses for specific rules
 public void withdraw(double amount) {
     if (amount <= 0) {
         System.out.println("Withdrawal amount must be positive.");
         return;
     }
     if (amount > balance) {
         System.out.println(getType() + " | Insufficient balance.");
         return;
     }
     balance -= amount;
     System.out.println(getType() + " | Withdrawn: " + amount + " | New Balance: " + balance);
 }

 // Polymorphic: each subclass returns its type
 public String getType() {
     return "BankAccount";
 }

 public void showSummary() {
     System.out.println("[" + getType() + "] " + holderName + " | A/C: " + accountNumber + " | Balance: " + balance);
 }
}

//Child #1: SavingsAccount — interest earning, no overdraft
class SavingsAccount99 extends BankAccount99 {
 private double interestRate; // annual %

 public SavingsAccount99(String accountNumber, String holderName, double openingBalance, double interestRate) {
     super(accountNumber, holderName, openingBalance);
     this.interestRate = interestRate;
 }

 public void applyAnnualInterest() {
     double interest = balance * (interestRate / 100.0);
     balance += interest;
     System.out.println(getType() + " | Interest applied: " + interest + " | New Balance: " + balance);
 }

 @Override
 public String getType() {
     return "SavingsAccount";
 }
}

//Child #2: CurrentAccount — supports overdraft up to a limit
class CurrentAccount99 extends BankAccount99 {
 private double overdraftLimit;

 public CurrentAccount99(String accountNumber, String holderName, double openingBalance, double overdraftLimit) {
     super(accountNumber, holderName, openingBalance);
     this.overdraftLimit = overdraftLimit;
 }

 @Override
 public void withdraw(double amount) {
     if (amount <= 0) {
         System.out.println("Withdrawal amount must be positive.");
         return;
     }
     double available = balance + overdraftLimit;
     if (amount > available) {
         System.out.println(getType() + " | Exceeds overdraft limit. Available: " + available);
         return;
     }
     balance -= amount; // balance may go negative
     System.out.println(getType() + " | Withdrawn: " + amount + " | New Balance: " + balance + " (OD limit: " + overdraftLimit + ")");
 }

 @Override
 public String getType() {
     return "CurrentAccount";
 }
}

//Child #3: LoanAccount — you "owe" money; deposit = repayment, withdraw = disbursement
class LoanAccount99 extends BankAccount99 {
 private double interestRate; // annual %, applied on outstanding (negative balance means you owe)

 public LoanAccount99(String accountNumber, String holderName, double initialLoanAmount, double interestRate) {
     // For a loan, we treat the balance as negative (amount owed).
     super(accountNumber, holderName, -Math.abs(initialLoanAmount));
     this.interestRate = interestRate;
 }

 @Override
 public void deposit(double amount) {
     // Repayment
     if (amount <= 0) {
         System.out.println("Repayment amount must be positive.");
         return;
     }
     balance += amount; // moves towards zero
     System.out.println(getType() + " | Repaid: " + amount + " | Outstanding: " + (-balance));
 }

 @Override
 public void withdraw(double amount) {
     // Additional disbursement (taking more loan)
     if (amount <= 0) {
         System.out.println("Disbursement amount must be positive.");
         return;
     }
     balance -= amount; // you owe more
     System.out.println(getType() + " | Disbursed: " + amount + " | Outstanding: " + (-balance));
 }

 public void applyAnnualInterest() {
     if (balance < 0) {
         double interest = (-balance) * (interestRate / 100.0);
         balance -= interest; // you owe more
         System.out.println(getType() + " | Interest added: " + interest + " | Outstanding: " + (-balance));
     } else {
         System.out.println(getType() + " | No outstanding loan to apply interest.");
     }
 }

 @Override
 public String getType() {
     return "LoanAccount";
 }
}

//Demo
public class Inheritance_demo2 {
 public static void main(String[] args) {
     BankAccount99 sa = new SavingsAccount99("SA-001", "Pravin Singh", 10000, 4.5);
     BankAccount99 ca = new CurrentAccount99("CA-101", "Ananya", 5000, 2000);
     BankAccount99 la = new LoanAccount99("LA-900", "Rahul", 200000, 10.0);

     // Polymorphic summaries
     sa.showSummary();
     ca.showSummary();
     la.showSummary();

     System.out.println("\n--- Transactions ---");
     sa.deposit(2000);
     sa.withdraw(3000);
     ((SavingsAccount99) sa).applyAnnualInterest();

     ca.withdraw(6500);   // allowed via overdraft
     ca.withdraw(2000);   // may exceed OD
     ca.deposit(1000);

     ((LoanAccount99) la).applyAnnualInterest();
     la.deposit(15000);   // repayment
     la.withdraw(25000);  // more disbursement
     ((LoanAccount99) la).applyAnnualInterest();

     System.out.println("\n--- Final Summaries ---");
     sa.showSummary();
     ca.showSummary();
     la.showSummary();
 }
}
