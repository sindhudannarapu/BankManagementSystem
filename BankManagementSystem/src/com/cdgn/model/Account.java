package com.cdgn.model;

public abstract class Account {
	private int id;
	private Customer customer;
	protected double balence;
	public Account(int id, Customer customer, double balence) {
		super();
		this.id = id;
		this.customer = customer;
		this.balence = balence;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public double getBalence() {
		return balence;
	}
	public void setBalence(double balence) {
		this.balence = balence;
	}
	@Override
	public String toString() {
		return "Account [id=" + id + ", customer=" + customer + ", balence=" + balence + "]";
	}
	public void deposit(double amount) {
		balence+=amount;
	}
	public abstract boolean withdraw(double amount);
}
