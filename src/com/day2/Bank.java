package com.day2;

public class Bank {



    // Open account

    public void openAccount(String accountType, double deposit) {

        if (accountType==("Savings")) {

            if (deposit >= 5000) {

                System.out.println("Savings account opened with Rs: " + deposit);

            } else {

                System.out.println("Savings account requires at least Rs: 5000. Savings account not opened");

            }

        } else if (accountType==("Current")) {

            if (deposit >= 10000) {

                System.out.println("Current account opened with Rs: " + deposit);

            } else {

                System.out.println("Current account requires at least Rs: 10000. Current Account not opened");

            }

        } else {

            System.out.println("Invalid account type");

        }

    }



    // Apply for loan 

    public void applyLoan(double salary, int creditScore) {

        if (salary >= 50000 && creditScore >= 700) {

            System.out.println("Loan approved up to RS: 10,00,000");

        } else if (salary >= 30000 && creditScore >= 650) {

            System.out.println("Loan approved up to Rs: 5,00,000");

        } else {

            System.out.println("Your loan is rejected due to low salary or credit score");

        }

    }



    // Apply for loan with co-applicant (method overloading)

    public void applyLoan(double salary, int creditScore, boolean hasCoApplicant) {

        if (hasCoApplicant && salary >= 25000 && creditScore >= 600) {

            System.out.println("Loan approved up to Rs: 4,00,000 with co-applicant");

        } else {

            applyLoan(salary, creditScore);

        }

    }



    // Create fixed deposit

    public void createFixedDeposit(double amount, int years) {

        if (amount < 10000) {

            System.out.println("FD requires at least 10,000rs. Sorry, your FD is not created ");

        }

        else {

                double rate;

                if (years >= 5) {

                    rate = 7.5;

                } else {

                    rate = 6.5;

                }

                System.out.println("FD of Rs: " + amount + " for " + years + " years at " + rate + "% interest is activated");

            }



    }

        public static void main(String[] args) {

            Bank bank = new Bank();



            // Account opening

            bank.openAccount("Savings", 3000);     // Less than 5000

            bank.openAccount("Savings", 7000);   // Opened Savings

            bank.openAccount("Current", 15000);    // Valid as more than 10000

            bank.openAccount("Current", 7000);   //Rejected Current

            bank.openAccount("Investment", 50000);  // Invalid type



            // Loan application

            bank.applyLoan(60000, 750);            // Rs: 10,00,000

            bank.applyLoan(60000, 650);			//Rs: 5,00,000

            bank.applyLoan(28000, 620);            // Rejected

            bank.applyLoan(28000, 620, true);// Rs: 4,00,000 with co-applicant condition true

            bank.applyLoan(28000, 620, false); // Rejected

           

            // Fixed deposit     

            bank.createFixedDeposit(5000, 3);      // Deposit very low, FD not created

            bank.createFixedDeposit(20000, 6);     // 7.5% interest because more than 5 yrs

            bank.createFixedDeposit(20000, 4);    // 6.5% interest because less than 5 yrs

    

    }

}