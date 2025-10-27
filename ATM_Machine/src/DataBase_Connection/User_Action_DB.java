package DataBase_Connection;

import java.sql.*;

public class User_Action_DB  extends DBconnection{

	public static int available_amount;
	
	public void Transaction(int SavedPin ,int Amount,String SavedName) throws SQLException {
		
		String query = "UPDATE Atm "
	             + "SET amount = ? "
	             + "WHERE user_pin = ? AND user_name = ?";
		
		Connection con =DBconnection .getConnection();
		
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1 , Amount);
		pst.setInt(2, SavedPin);
		pst.setString(3, SavedName);
		
		pst.executeUpdate();
		System.out.println("The Amount has been Deposited sucessfully");
		con.close();
	}
	
	public void Check_Balance(int SavedPin , String SavedName )throws Exception{
				
		String query = "Select amount FROM atm where user_pin = ? AND user_name = ?";
				
		Connection con =DBconnection .getConnection();
				
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1 , SavedPin);
		pst.setString(2, SavedName);
				
		ResultSet rs =pst.executeQuery();
		if (rs.next()) {
			int available = rs.getInt("amount");
			System.out.println("The Available balance is: " + available);
		} else {
			System.out.println("No account found with the provided credentials.");
			}		
			con.close();
		}
	public void Updation(int SavedPin , String SavedName )throws Exception{
		
		String query = "Select amount FROM atm where user_pin = ? AND user_name = ?";
				
		Connection con =DBconnection .getConnection();
				
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1 , SavedPin);
		pst.setString(2, SavedName);
				
		ResultSet rs =pst.executeQuery();
		if (rs.next()) {
			int available = rs.getInt("amount");
			available_amount = available;
			con.close();
		}
	}
}
