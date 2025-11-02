package com.cdgn.service;

import java.util.HashMap;
import java.util.Map;

import com.cdgn.model.Account;
import com.cdgn.model.CurrentAccount;
import com.cdgn.model.Customer;
import com.cdgn.model.SavingAccount;

public class BankService {
	HashMap<Integer, Customer> customers=new HashMap<Integer,Customer>();
	HashMap<Integer,Account> accounts = new HashMap<Integer,Account>();
	public void createCustomer(int id, String name) {
		Customer customer = new Customer(id, name);
		customers.put(id, customer);
		System.out.println("Customer created successffully........");
	}
	public void createAccount(int acc_id, int cus_id, String type, double balence) {
		if(customers.containsKey(cus_id)) {
			if(type.equalsIgnoreCase("saving")) {
				Account account= new SavingAccount(acc_id, customers.get(cus_id), balence);
				accounts.put(acc_id, account);
				System.out.println("Saving Account Created Successufully..............");
			}
			else {
				if(type.equalsIgnoreCase("current")) {
					Account account = new SavingAccount(acc_id,customers.get(cus_id),balence);
					accounts.put(acc_id, account);
					System.out.println("current account created successfully");
				}
				else {
					System.out.println("Invalid Accout Type");
				}
			}
		}
		else {
			System.out.println("Invalid Customer ID......");
		}
		
	}
	public void withdraw(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			if(account.withdraw(amount)) {		
			//account.withdraw(amount);
			System.out.println("******* Amount withdraw successfull ******* \n"
					+ " Remaining balance is:"+account.getBalence());
			}
			else {
				System.out.println("Insufficient balance......");
			}
		}
		else {
			System.out.println("Invalid account number");
}
		
	}
	public void deposit(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);		
			account.deposit(amount);
			System.out.println("******* Amount deposited successfull ******* \n"
					+ " Remaining balance is:"+account.getBalence());
		}
		else {
			System.out.println("Invalid account number");
		}
	}

	public void checkBalance(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);		
			System.out.println("Available balance is: "+account.getBalence());
		}
		else {
			System.out.println("Invalid account number");
		}
		
	}
	public void viewAccount(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);		
			System.out.println("Available balance is: "+account.getBalence());
		}
		else {
			System.out.println("Invalid account number");
		}
	}

	public void viewAllAccounts() {
       for(Map.Entry<Integer,Account>account:accounts.entrySet()) {
       System.out.println(account);
       }
		
	}
	
	}
			