package com.Atm;

import java.util.Scanner;
public class AtmImplements implements AtmInt{
	Scanner sc = new Scanner(System.in);
	User user=null;
	public AtmImplements(User user) {
		this.user=user;
	}
	@Override
	public void checkbalance() {
		int bal = user.getBalance();

		System.out.println(bal);
	}

	@Override
	public void deposite() {
		System.out.println("Enter the amount you want to deposit");
		int amount = sc.nextInt();
		int balance = amount + user.getBalance();
		user.setBalance(balance);
		System.out.println("Your new balance  :" + user.getBalance());		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter the amount you want to withDraw");
		int amount = sc.nextInt();
		if (amount < user.getBalance()) {
			int balance = user.getBalance() - amount;
			user.setBalance(balance);
			System.out.println("Your Remaining Balance " + user.getBalance());
		} else {
			System.out.println("Insufficient funds");
		}		
	}

	@Override
	public void changepin() {
		System.out.println("Enter Your old pin");
		int pin = sc.nextInt();
		if (pin == user.getPin()) {
			System.out.println("enter your new pin");
		} else {
			System.out.println("Invalid old pin");
		}
	}
	@Override
	public void exit() {
		
	}

	

}
