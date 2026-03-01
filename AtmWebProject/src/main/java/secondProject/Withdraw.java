package secondProject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;
import java.util.Scanner;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/Withdraw")
public class Withdraw extends GenericServlet{
	
	
public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {

	String p = req.getParameter("pin");
	String mob = req.getParameter("mobileNumber");
	String amount = req.getParameter("amt");
	
	int pin = Integer.valueOf(p);
	long monileNumber = Long.valueOf(mob);
	long wda = Long.valueOf(amount);
	
	
	
	String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
	String update = "update bank set balance=? where pin=? AND mobNumber=?";
	String pinCh = "select * from bank where pin=? AND mobNumber=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(update);
		PreparedStatement ps1 = connection.prepareStatement(pinCh);
		PrintWriter pw = resp.getWriter();
		ps1.setInt(1, pin);
		ps1.setString(2, mob);
		ResultSet res = ps1.executeQuery();
		if (res.next()) {
			ps.setInt(2, pin);
			ps.setString(3, mob);
			long balance = Long.valueOf(res.getString(3));
			if (wda<=balance) {
				balance-=wda;
				String bal = String.valueOf(balance);
				ps.setString(1, bal);
				int num = ps.executeUpdate();
				if (num!=0) {
					pw.println("Amount Withdraw Successfull.......");
					ResultSet res1 = ps1.executeQuery();
					if (res1.next()) {
						pw.println("Updated Balance : "+res1.getString(3)+"-/RS");
					}
				} else {
					pw.println("Withdraw Unsuccessfull.....!");
				}
			} else {
					pw.println("Amount Not Available ....!");
			}
		} else {
			pw.println("No Data Found");
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
