package com.Atm;

import java.util.Scanner;

public class MainAtm {

	public static void main(String[] args) {
   
    User[] user= new User[4];
    user[0] = new User(1234,"kavya",4321,20000);
    user[1] = new User(2345,"navya",5432,40000);
    user[2] = new User(3456,"bhavya",6543,90000);
    user[3] = new User(4567,"divya",7654,70000);
    
    System.out.println("======Welcome to the ATM=======");
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter your Accno:");
    int Accno=sc.nextInt();
    System.out.println("Enter your Pin:");
    int Pin=sc.nextInt();
    
    
    User u=null;
    boolean Status=false;
    
      
    for(User u1:user) {
    	if(Pin==u1.getPin() && Accno==u1.getAccno()) {
    		u=u1;
    		Status=true;
    		break;
    	}
    }
    
    while(Status) {
    System.out.println("----Banking------");
    System.out.println("1.Deposit");
    System.out.println("2.Withdraw");
    System.out.println("3.CheckBalance");
    System.out.println("4.pinChange");
    System.out.println("5.Exit");
    System.out.println("Enter your Choice:");
    
    
    int choice=sc.nextInt();
    AtmImplements atml=new AtmImplements(u);
    switch(choice) {
    case 1->atml. deposite();
    case 2->atml. withdraw();
    case 3->atml. checkbalance();
    case 4->atml.changepin();
    case 5-> {Status = false ;
    	System.out.println("Thanks for choosing Atm services");
    }
    default -> System.out.println("Invalid Choice");
    
  
  
     
    }
    	
    }
    
    
	}

}
