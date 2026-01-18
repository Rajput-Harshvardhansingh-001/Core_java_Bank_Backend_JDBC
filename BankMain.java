/*adding gui using awt awt  and awt.event*/

package com.wipro.bank.service;

import java.awt.*;
import java.awt.event.*;

import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import com.wipro.bank.util.*;
import com.wipro.bank.bean.*;
import com.wipro.bank.dao.*;
class BankMain{
	static Scanner s1 = new Scanner(System.in);
	static BankDAO bankdao = new BankDAO();
	static TransferBean transferBean = new TransferBean();
	public static String checkBalance(String accountNumber){
		
		boolean validateAcc = bankdao.validateAccount(accountNumber);
		float bal;
		String op;
		if(validateAcc == true){
			bal = bankdao.findBalance(accountNumber);
			op = "BALANCE IS :"+bal;
			return op;
		}
		else{
			op ="ACCOUNT NUMBER INVALID";
			return op;
		}
	}
	
	
	public static String transfer(TransferBean transferBean){
		if (transferBean == null)
			return "INVALID"; 
			
		boolean bl = bankdao.transferMoney(transferBean);
		if(bl == true){
			bankdao.updateBalance(transferBean.getFromAccountNumber() , transferBean.getToAccountNumber() , transferBean);
			return "SUCCESS";
		}
		else
			return "Failed";
	}
	
	public static void main(String[] ar){ 
		System.out.println("main menu \n 1. check Balance \n 2. Money Transfer");
		int choice = s1.nextInt();
		int k=0;
		do{
			switch(choice){
				case 1:
					System.out.print("ENTER ACCOUNT NUMBER : ");
					String accNumber = s1.next();
					System.out.println(checkBalance(accNumber));
					break;
				
				case 2:
					System.out.println("ENTER  FROM ACCOUNT NUMBER :");
					String accNum = s1.next();
					transferBean.setFromAccountNumber(accNum);
					
					System.out.println("ENTER TO ACCOUNT NUMBER :");
					String bnAccNum = s1.next();
					transferBean.setToAccountNumber(bnAccNum);
					
					//System.out.println("ENTER DATE OF TRANSACTION IN FORMATE 'YYYY-MM-DD' :");
					//String Tdate = s1.next();
					//SimpleDateFormat  dateFormat = new SimpleDateFormat();
					//java.util.Date trnsfrDate = dateFormat.parse(Tdate);
					//transferBean.setDateOfTransaction(trnsfrDate);
					
					//to get date type input from user
					try {
						System.out.println("ENTER DATE OF TRANSACTION IN 'YYYY-MM-DD' FORMAT :");
						String Tdate = s1.next();  // Read input as string

						// Explicitly declare the date formatter
						SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

						// Convert input string to java.util.Date
						java.util.Date trnsfrDate = dateFormat.parse(Tdate);

						// Assuming transferBean is an instance of a class
						transferBean.setDateOfTransaction(trnsfrDate);

						System.out.println("Transaction Date Saved: " + trnsfrDate);
					} 
					catch (Exception e) {
						System.out.println("Invalid date format! Please enter in YYYY-MM-DD format.");
					}	
					
					
					System.out.println("ENTER AMOUNT :");
					int amnt = s1.nextInt();
					transferBean.setAmount(amnt);
					
					boolean b1 = bankdao.validateAccount(accNum);
					boolean b2 = bankdao.validateAccount(bnAccNum);
					if(b1 ==true && b2 == true){
						try{
							if(bankdao.findBalance(accNum)>=transferBean.getAmount()){
							System.out.println(transfer(transferBean));
						}
						else 
							throw new InsufficientFundsException();
						}
						catch(InsufficientFundsException e){
							System.out.println(e);
						}
					}
					else
						System.out.println("INVALID ACCOUNT");
					
					break;
					
				default :
					System.out.println("INVALID INPUT CHOOSE FROM 1. OR 2.");
					System.out.println("main menu \n 1. check Balance \n 2. Money Transfer");
					choice = s1.nextInt();
					break;
			}
			System.out.println("type 0 for exit !");
			k = s1.nextInt();
		}while(k!=0);
		
	}
}