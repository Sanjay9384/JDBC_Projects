package Bank_Account_Management;

import java.util.Scanner;
import java.sql.SQLException;

public class BankMain {

	public static void main(String[] args) throws SQLException {
		DbConnection.getConnection();
		Scanner sc = new Scanner(System.in);
		int option;
		
		
		
		while(true) {
			System.out.println("Choose your action: ");
			System.out.println("1. Account Creation   2. Deposit Money 3. Withdraw Money 4. Balance");
			option = sc.nextInt();
			switch(option) {
			
			case 1:{
				Account acc = new Account();
				acc.InsertAccDetails(acc.getAccount_No(), acc.getName(), acc.getMail(), acc.getBalance());
				break;
			}
			case 2:{
				DepositMoney deposit = new DepositMoney();
				break;
			}
			case 3:
					{
						
					}
				case 4:
					{
						
					}
				default:{ System.out.println("Please choose valid action");}
			}
			
		}
	}

}

