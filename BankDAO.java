package com.wipro.bank.dao;
import java.util.*;
import java.sql.*;
import com.wipro.bank.util.*;
import com.wipro.bank.bean.*;
	public class BankDAO
	{
	static Connection conct = DBUtil.getDBConnection();
	TransferBean transferBean = new TransferBean();
	
	public int generateSequenceNumber(){
		Random rdm = new Random();
		int SequenceNumber = rdm.nextInt(1000,9999);
		return SequenceNumber;
	}
	
	// lets assume that the value are inserted in TransferBean class by user..
	String accountNumber = transferBean.getFromAccountNumber();
	public boolean validateAccount(String accountNumber){
		try{
			PreparedStatement pstm = conct.prepareStatement("select Account_Number from ACCOUNT_TBL where Account_Number = ?");
			pstm.setString(1,accountNumber);
			ResultSet rs = pstm.executeQuery();
			boolean exists = rs.next();
			return exists;
		}
		catch(Exception e){
			System.out.println(e);
			return false;
		}
	}

	
	public float findBalance(String accountNumber){
		//Check account_tbl and return balance if accountNumber is valid else return -1
		float Balance;
		try{
			PreparedStatement pstm = conct.prepareStatement("select Balance from ACCOUNT_TBL where Account_Number = ?");
			pstm.setString(1,accountNumber);
			ResultSet rs = pstm.executeQuery();
			if(rs.next()){
				Balance = rs.getFloat(1);
				return Balance;
			}
			else{
				return -1;
			}
	    }
		catch(Exception e){
			System.out.println(e);
			return -1;
		}
	}
	
	public boolean transferMoney(TransferBean transferBean){
		try{
			PreparedStatement pst = conct.prepareStatement("insert into TRANSFER_TBL values(?,?,?,?,?);");
			pst.setInt(1,generateSequenceNumber());
			pst.setString(2,transferBean.getFromAccountNumber());
			pst.setString(3,transferBean.getToAccountNumber());
			pst.setDate(4, new java.sql.Date(transferBean.getDateOfTransaction().getTime()));
			pst.setFloat(5,transferBean.getAmount());
			int a=pst.executeUpdate();
			if(a==1)
				return true;
			else
				return false;
			}
		catch(Exception e){
			System.out.println(e);
			return false;
		}
	}
	
	String benifAccNo = transferBean.getToAccountNumber();
	
	
	
	public boolean updateBalance(String accountNumber, String benifAccNo , TransferBean transferBean){
		float newBalanceSender=findBalance(accountNumber) - transferBean.getAmount();
		float newBalanceReceiver = findBalance(benifAccNo) + transferBean.getAmount();
		try{
			PreparedStatement pstm = conct.prepareStatement("update ACCOUNT_TBL set balance = ? where Account_Number = ?");
			pstm.setFloat(1,newBalanceSender);
			pstm.setString(2,accountNumber);
			int a = pstm.executeUpdate();
			if(a==1){
				try{
					PreparedStatement psm = conct.prepareStatement("update ACCOUNT_TBL set balance = ? where Account_Number = ?");
					psm.setFloat(1,newBalanceReceiver);
					psm.setString(2,benifAccNo);
					int b = psm.executeUpdate();
					if(b==1)
						return true;
					else
						return false;
					}
					
					catch(Exception e){ 
						System.out.println(e);
						return false;
					}
			}
			else
				return false;
		}
		catch(Exception e){
			System.out.println(e);
			return false;
		}
	}
}
