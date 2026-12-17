/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class BankingSystem {
    private final List<Account> accounts;
    
    public BankingSystem() {
        this.accounts = new ArrayList<>();
       
    }
    
// this helps create the account
    
    public boolean createAccount(String accNo, String name, double initialBalance) {
        if (accNo == null || accNo.isBlank() || name == null || name.isBlank()) {
            System.out.println("ERROR MESSAGE: account number and holder name are required.");
            return false;
        }
        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            System.out.println("ERROR MESSAGE: opening balance must be finite and non-negative.");
            return false;
        }
        
        if (findAccount(accNo)!=null) {
            System.out.println("ERROR MESSAGE:this account already exists");
            return false;
        }
        
        accounts.add(new Account(accNo, name, initialBalance));
        System.out.println("Account " + accNo + " created");
        return true;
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
        int index = SearchSort.findAccountIndex(accounts, accNo);
        return index < 0 ? null : accounts.get(index);
    }

    public boolean deleteAccount(String accNo) {
        int index = SearchSort.findAccountIndex(accounts, accNo);
        if (index < 0) {
            return false;
        }
        accounts.remove(index);
        return true;
    }

    public List<Account> getAccounts() {
        return Collections.unmodifiableList(new ArrayList<>(accounts));
    }
    // Sort accounts by balance in ascending order
    public void sortAccountsByBalance() {
    accounts.sort((a, b) ->
        Double.compare(a.getBalance(), b.getBalance()));
 }
}
