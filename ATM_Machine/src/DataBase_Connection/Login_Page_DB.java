package DataBase_Connection;

import java.sql.*;

public class Login_Page_DB {
	
	public static void new_user(int User_Pin ,int Amount , String NewUser)throws Exception{
		
		String query = "INSERT INTO Atm (User_Pin, user_name, amount) VALUES (?, ?, ?)";
		
		Connection con =DBconnection .getConnection();	
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1 , User_Pin);
		pst.setString(2, NewUser);
		pst.setInt(3, Amount);
		
		pst.executeUpdate();
		System.out.println("New User has been created sucessfully");
		con.close();
	}
	
	public static void old_user( int SavedPin , String SavedName ) throws SQLException {
		
		String query = " SELECT * FROM Atm WHERE user_pin = ? AND user_name = ?";
		
		Connection con =DBconnection .getConnection();
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1 , SavedPin);
		pst.setString(2, SavedName);
		
		ResultSet rs = pst.executeQuery();
		
		if(rs.next()) {
			System.out.println("User Details found:");
        } else {
            System.out.println("No Details found for given ID and Name.");
            System.exit(0);
        }
	}
}
