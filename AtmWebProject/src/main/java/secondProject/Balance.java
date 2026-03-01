package secondProject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/Balance")
public class Balance extends GenericServlet{

	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		

		String p = req.getParameter("pin");
		String mob = req.getParameter("mobileNumber");
		
		int pin = Integer.valueOf(p);
		long monileNumber = Long.valueOf(mob);
		
		
		
		String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
		String update = "update bank set balance=? where pin=? AND mobNumber=?";
		String pinCh = "select * from bank where pin=? AND mobNumber=?";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps1 = connection.prepareStatement(pinCh);
			PrintWriter pw = resp.getWriter();
			ps1.setInt(1, pin);
			ps1.setString(2, mob);
			ResultSet res = ps1.executeQuery();
			if (res.next()) {
				pw.println("Available Balance :-> "+(res.getString(3))+"-/RS");
			} else {
				pw.println("<h1 style=color:red><center>No Data Found<center><h1>");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
}
