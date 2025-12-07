package Bank_Account_Management;

import java.sql.*;
import java.util.*;
import java.util.Random;

public class Account {

	private static int account_No;
	private static String name;
	private static String mail;
	private static double balance;
	
	Scanner sc = new Scanner(System.in);

	public int getAccount_No() {
		return account_No;
	}

	public void setAccount_No(int account_No) {
		this.account_No = account_No;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public Scanner getSc() {
		return sc;
	}

	public void setSc(Scanner sc) {
		this.sc = sc;
	}
	
	public Account() {
		
		Random random = new Random();
		account_No = 1000 + random.nextInt(1001);
		System.out.println("Enter Your Name : ");
		name = sc.next();
		
		while(true) {
			System.out.println("Enter Your Gmail Id : ");
			mail = sc.next();
		  if (mail.endsWith("@gmail.com")) {
	            break;
	        }
		  else {
			  System.out.println("Invalid: Gmail must end with @gmail.com");
		  }
		}
		System.out.println("Enter The Opening Amount : ");
		balance = sc.nextDouble();
	}
	
	public void InsertAccDetails(int account_No, String name, String mail, Double balance) throws SQLException {
		Connection conn = DbConnection.getConnection();
		
		String query = "Insert into account values(?,?,?,?);";
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setInt(1, account_No);
		ps.setString(2, name);
		ps.setString(3, mail);
		ps.setDouble(4, balance);
		
		int result = ps.executeUpdate();
		
		if(result > 0) {
			System.out.println(name+ " Account Details Inserted Successfully");
			System.out.println("Your account number: "+account_No);
		}
	}
	
	}



