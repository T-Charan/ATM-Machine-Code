package DataBase_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
	private static final String Url = "jdbc:mysql://localhost:3306/atm_db";
	private static final String Username = "root";
	private static final String Password = "Charan@7024";
	
	public static Connection getConnection() throws SQLException{
	
		return DriverManager.getConnection(Url, Username, Password);
	}
}
