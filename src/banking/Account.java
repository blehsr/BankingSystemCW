/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking;

import java.time.LocalDate;

public class Account {
    
        // basic acc details for user
        private String accountNumber;
        private String holderName;
        private LocalDate openingDate;
        private double balance; // double used instead for more precision
        private ActivityQueue activities;
        
        public Account(String accountNumber, String holderName, double openingBalance) {
           
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.openingDate = LocalDate.now();
            this.balance = openingBalance;
            this.activities = new ActivityQueue();
            
        }
        
        // getters
        
        public String getAccountNumber() { return accountNumber; }
        public String getHolderName() { return holderName; }
        public LocalDate getOpeningDate() { return openingDate; }
        public double getBalance() { return balance; }
        public ActivityQueue getActivities() { return activities; }
        
        
        // depositing logic
        
        public boolean deposit(double amount) {
            if (!Double.isFinite(amount) || amount <= 0){
                System.out.println("ERROR: the deposit you put in must be positive");
                return false;
            }
            
            balance += amount;
            activities.add(new Activity("deposit", amount));
            return true;
        }
      
        // withdrawing logic
        public boolean withdraw(double amount){
            if (!Double.isFinite(amount) || amount<=0) {
                System.out.println("ERROR: your withdrawal must be positive.");
                return false;
                
            }
            if (amount > balance) {
                System.out.println("ERROR: there is not enough money");
                return false;
            }
            balance -= amount;
            activities.add(new Activity("withdraw", amount));
            return true;
    }
        @Override
        public String toString() {
        return "Acc:" + accountNumber
            + " | Name:" + holderName
            + " | Opening Date:" + openingDate
            + " | Balance: £" + String.format("%.2f", balance);
}
    
}
