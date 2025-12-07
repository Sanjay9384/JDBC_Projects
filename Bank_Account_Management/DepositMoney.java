package Bank_Account_Management;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class DepositMoney {
	private int account_no;
	private int amount;
	

	public DepositMoney() throws SQLException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Account Number: ");
		account_no = sc.nextInt();
		
		Connection conn = DbConnection.getConnection();
		String query = "Select count(account_No),balance from account where account_No = ?";
		
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setInt(1, account_no);
		
		ResultSet rs = ps.executeQuery();
		
		rs.next();
		
		if(rs.getInt(1) > 0) {
			System.out.println("Account Found!");
			System.out.println("Enter the amount to deposit: ");
			amount = sc.nextInt();
			amount += rs.getInt(2);
			String depositQuery = "Update account set balance = ? where account_No = ?";
			PreparedStatement ps2 = conn.prepareStatement(depositQuery);
			ps2.setInt(1, amount);
			ps2.setInt(2, account_no);
			
			int rows = ps2.executeUpdate();
			if(rows > 0) {
				System.out.println("Available Balance: "+amount);
			}
			else {
				System.out.println("Error");
			}
			
		}
		else {
			System.out.println("---- Account Not Found ----\n---- Please enter the valid account number :) ----");
		}
		
		
		
	}
}  
