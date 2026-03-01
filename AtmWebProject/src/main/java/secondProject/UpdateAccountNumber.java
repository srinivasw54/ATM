package secondProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdateAccountNumber {

	public static void main(String[] args) {
		String accno = "1000000000110";
		
		String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
		String check = "select * from bank";
		
		try {
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(check);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
