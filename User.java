package com.Atm;

public class User {
   int Accno;
   String Accholder;
   int pin;
   int balance;
   public int getAccno() {
	return Accno;
   }
   public void setAccno(int accno) {
	this.Accno = accno;
   }
   public String getAccholder() {
	return Accholder;
   }
   public void setAccholder(String accholder) {
	this.Accholder = accholder;
   }
   public int getPin() {
	return pin;
   }
   public void setPin(int pin) {
	this.pin = pin;
   }
   public int getBalance() {
	return balance;
   }
   public void setBalance(int balance) {
	this.balance = balance;
   }
   public User(int accno, String accholder, int pin, int balance) {
	super();
	this.Accno = accno;
	this.Accholder = accholder;
	this.pin = pin;
	this.balance = balance;
   }

	
}
