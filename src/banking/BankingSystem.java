/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking;

import java.util.ArrayList;
import java.util.List;


public class BankingSystem {
    private List<Account> accounts;
    
    public BankingSystem() {
        this.accounts = new ArrayList<>();
       
    }
    
// this helps create the account
    
    public void createAccount(String accNo, String name, double iniialBalance){
        if (initialBalance < 0){
            System.out.println("ERROR MESSAGE: balance can't be negative.");
            return;
        }
        
        if (findAccount(accNo)!=null) {
            System.out.println("ERROR MESSAGE:this account already exists");
            return;
        }
        
        accounts.add(new Account(accNo, name, inititalBalance));
        System.out.println("Account"+ accNo + "created");
        
    }
    
    
    // this helps display the accounts
    
    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("no account is found here");
            return;
        }
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
    
    // method to help find the acc
    
    public Account findAccount(String accNo){
        for (Account acc : accounts){
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }
}
