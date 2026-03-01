package secondProject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/EmployeeDetails")
public class EmployeeDetails extends GenericServlet
{
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String sal = req.getParameter("salary");
		long salary = Long.valueOf(sal);
		String dept = req.getParameter("deptno");
		int deptno = Integer.valueOf(dept);
		
		
		String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String insert = "insert into employee(name,salary,deptno)values(?,?,?)";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(insert);
			ps.setString(1, name);
			ps.setLong(2, salary);
			ps.setInt(3, deptno);
			int num = ps.executeUpdate();
			PrintWriter pw = resp.getWriter();
			if (num!=0) {
				pw.println("Data Insertion Success");
			} else {
				pw.println("No Data Inserted.....!");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
