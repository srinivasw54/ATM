package withFrontEnd;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.Scanner;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/UserDetails")
public class UserDetails extends GenericServlet{
public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
	String p = req.getParameter("pin");
	String mobile = req.getParameter("mobileNumber");
	int pin = convertPin(p);
	long mobileNumber = convertMobile(mobile);
	
	
	
	
	String com= "NSV";
	//int pin=8877;
	//long mobile =9381262355l;
	String mobno = convert(mobileNumber);
	String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
	String pinCh = "select * from bank where pin=? AND mobNumber=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps1 = connection.prepareStatement(pinCh);
		Scanner scan = new Scanner(System.in);
		System.out.println();
		
		ps1.setInt(1, pin);			
		ps1.setString(2, mobno);
		ResultSet res = ps1.executeQuery();
		boolean data=res.next();
		PrintWriter pw = resp.getWriter();
	if(	mobno.equals(res.getString(4))) {
		if(data) {
			String mob = mobile(res.getString(4));
			String acc = mobile(res.getString(5));
			String p1 = pin(res.getInt(8));
			pw.println("Account Id : "+(com+res.getInt(1)));
			pw.println("Account Holder Name : "+name(res.getString(2)));
			pw.println("Available Balance : "+res.getString(3)+"_/RS");
			pw.println("Mobile Number : "+mob);
			pw.println("Account Number : "+acc);
			pw.println("Account Branch : "+res.getString(6));
			pw.println("Account Pin : "+p1);
		}else {
		pw.println("No Data Found....!");
		}
	}
		}catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}	
}
public static long convert(String num) {
	long convert = Long.valueOf(num); 
	return convert;
}
public static String convert(long num) {
	String convert = String.valueOf(num); 
	return convert;
}
public static long convertMobile(String num) {
	long mobile = Long.valueOf(num);
	return mobile;
}
public static int convertPin(String num) {
	int pin = Integer.valueOf(num);
	return pin;
}
public static String mobile(String num1) {
	String num =num1;
	char[] ch = num.toCharArray();
	String number="";
	int n = num.length();
	for (int i=0; i<ch.length; i++)
	{
		if ((i>=2) && (i<=n-3))
		{
			ch[i]='*';
			number=number+ch[i];
		}
		else
		{
			number=number+ch[i];
		}
	}
	//System.out.println(number);
	return number;
}
public static String pin(int num) {
String pin= String.valueOf(num);
String newPin="";
char[] ch = pin.toCharArray();
for (int i = 0; i < ch.length; i++) {
	ch[i]='*';
	newPin+=ch[i];
}
	return newPin;
}
public static String name(String name) {
	String convert="";
	char[] ch = name.toCharArray();
	for (int i = name.length()-1; i >=0 ; i--) { 
		convert+=ch[i];
	}
	return convert;
}
}
