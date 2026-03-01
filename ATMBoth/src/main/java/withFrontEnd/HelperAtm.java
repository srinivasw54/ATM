package withFrontEnd;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;
import java.util.Scanner;

public class HelperAtm {
	public static void main(String[] args) {
		String i = "101";
		String accountNumber = "321654987021";
		String name = "Raju";
		String mobNumber = "7013395381";
		String balance = "999000000";
		String p = "1994";
		
		
		int id = Integer.valueOf(i);
		int pin = Integer.valueOf(p);
		
		String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
		String url1 = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String insert = "insert into bank values(?,?,?,?,?,?,?,?)";
		String empCh = "select * from tejm32.emp where empid=?";
		String ret = "select * from bank where pin=? AND mobNumber=?";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			Connection cn = DriverManager.getConnection(url1);
		PreparedStatement ps = connection.prepareStatement(insert);
		PreparedStatement ps1 = connection.prepareStatement(empCh);
		PreparedStatement ps2 = connection.prepareStatement(ret);
		String lastId = "select * from srinivasbank.bank";
		ps1.setInt(1, id);
		ResultSet res = ps1.executeQuery();

		PreparedStatement pq = cn.prepareStatement(lastId);
	ResultSet result = pq.executeQuery();
		int last=0;
		if(result.next()) {
			result.last();
			last = result.getInt(1);
			System.out.println("Last Id Number = "+last);
		}else {
			System.out.println("Id Not Found");
		}
		
		//PrintWriter pw = resp.getWriter();
		last++;
		if (res.next()) {
			String branch = "NSVBRANCH";
			String ifsc="NSV00002";
			ps.setInt(1, last);
			ps.setString(2, name);
			ps.setString(3, balance);
			ps.setString(4, mobNumber);
			ps.setString(5, accountNumber);
			ps.setString(6, branch);
			ps.setString(7, ifsc);
			ps.setInt(8, pin);
			int num = ps.executeUpdate();
			if (num!=0) {
				System.out.println("Account Created");
				//pw.println("Account Created");
				String com = "NSV";
				ps2.setInt(1, pin);
				ps2.setString(2, mobNumber);
				ResultSet res2 = ps2.executeQuery();
				if (res2.next()) {
						String mob1 = mobile(res2.getString(4));
						String acc = mobile(res2.getString(5));
						String p1 = pin(res2.getInt(8));
						System.out.println("Account Id : "+(com+res2.getInt(1)));
						System.out.println("Account Holder Name : "+res2.getString(2));
						System.out.println("Available Balance : "+res2.getString(3)+"_/RS");
						System.out.println("Mobile Number : "+mob1);
						System.out.println("Account Number : "+acc);
						System.out.println("Account Branch : "+res2.getString(6));
						System.out.println("Account Pin : "+p1);
					}
			} else {
				System.out.println("DATA Not Fetched");
			}
		} else {
			System.out.println("Account Not Created ");
		}
		} catch (Exception e1) {
			e1.printStackTrace();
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
	}

