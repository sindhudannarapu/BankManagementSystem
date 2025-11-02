package com.cdgn.view;

import java.util.Scanner;

import com.cdgn.service.BankService;

public class BankManagementSystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BankService bank=new BankService();
		int service=0;
		do {
		System.out.println("Enter your service\n"
				+ "***********************************\n"
				+ "1.Create customer\n"
				+ "2.Create Account\n"
				+ "3.Withdraw\n"
				+ "4.Deposit\n"
				+ "5.Check Balance\n"
				+ "6.View Account\n"
				+ "7.View All Account\n"
				+ "***********************************");
		service = sc.nextInt();
		switch(service) {
		case 1:{
			System.out.println("Enter id");
			int id=sc.nextInt();
			System.out.println("Enter name");
			String name=sc.next(); 
			bank.createCustomer(id,name);
			break;
		}
		case 2:{
			System.out.println("Enter customer_id");
			int cus_id=sc.nextInt();
			System.out.println("Enter Account_id");
			int acc_id=sc.nextInt();
			System.out.println("Enter account type");
			String type=sc.next();
			System.out.println("Enter balance");
			double balence=sc.nextDouble();
			bank.createAccount(acc_id, cus_id,type,balence);
			break;
		}
		case 3:{
			System.out.println("Enter account id");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to withdraw");
			double amount=sc.nextDouble();
			bank.withdraw(acc_no,amount);
			break;
		}
		case 4:{
			System.out.println("Enter account id: ");
			int acc_no = sc.nextInt();
			System.out.println("Enter amount to deposit: ");
			double amount = sc.nextDouble();
			bank.deposit(acc_no,amount);
			break;
		}
		case 5:{
			System.out.println("Enter account id");
			int acc_no = sc.nextInt();
			bank.checkBalance(acc_no);
			break;
		}
		case 6:{
			System.out.println("Enter account id");
			int acc_no = sc.nextInt();
			bank.viewAccount(acc_no);
			break;
		}
		case 7:{
			bank.viewAllAccounts();
			break;
		}
		case 8:{
			System.out.println("*****Thank you for visting us*****");
		}
		default:
			break;
		}
		}while(service !=8);
	}

}
