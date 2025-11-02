package com.cdgn.model;

public class SavingAccount extends Account {
	double MINIMUM_BALENCE = 1000;
	public SavingAccount(int id, Customer customer, double balence) {
		super(id, customer, balence);
		
	}

	@Override
	public boolean withdraw(double amount) {
		if(balence-amount>=MINIMUM_BALENCE) {
			balence-=amount;
		return true;
		}
		return false;
	}
	
}
