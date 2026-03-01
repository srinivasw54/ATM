package secondProject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/PinChange")
public class PinChange extends GenericServlet{

	
public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {

	String p = req.getParameter("pin");
	String np = req.getParameter("pin1");
	String mob = req.getParameter("mobNumber");
	
	int pin = Integer.valueOf(p);
	int newPin = Integer.valueOf(np);
	
	String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
	String pinCh = "select * from bank where pin=? AND mobNumber=?";
	String update = "update bank set pin=? where mobNumber=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps1 = connection.prepareStatement(pinCh);
		PreparedStatement ps = connection.prepareStatement(update);
		PrintWriter pw = resp.getWriter();
		ps1.setInt(1, pin);
		ps1.setString(2,mob);
		ResultSet res = ps1.executeQuery();
		if (res.next()) {
			pw.println("Data Verified & Setting New PIN");
			ps.setInt(1, newPin);
			ps.setString(2, mob);
		int num = ps.executeUpdate();
		if (num!=0) {
			pw.println("Pin Changed Successfully");
		} else {
				pw.println("Pin Not Changed ");
		}
		} else {
			pw.println("Data Not Found");
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public static int pin(int num) {
	int count=0;
	while(num!=0) {
		count++;
		num/=10;
	}
	return count;
}
}
