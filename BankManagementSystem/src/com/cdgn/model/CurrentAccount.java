package com.cdgn.model;

public class CurrentAccount extends Account{
	double OVERDRAFT_AMOUNT=5000;
	public CurrentAccount(int id, Customer customer, double balence) {
		super(id, customer, balence);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean withdraw(double amount) {
		if(balence-amount>= -OVERDRAFT_AMOUNT) {
			balence-=amount;
		return true;
		}
		return false;
	}
	
}
