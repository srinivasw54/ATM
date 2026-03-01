package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;
import java.util.Scanner;

public class WithoutPin {

public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
	boolean loop = true;
	while (loop) {
		System.out.println("Welcome To Srinivas Bank ");
		System.out.println();
		System.out.println("Enter 1 to Balance Enquiry");
		System.out.println("Enter 2 For Withdraw");
		System.out.println("Enter 3 For Deposit");
		System.out.println("Enter 4 For Pin Setting ");
		System.out.println("Enter 5 To Get Account Details");
		System.out.println("Enter 6 If You R Employee ");
		System.out.println("Enter 7 To Exit From Main Screen");
		System.out.println();
		System.out.print("Enter option :-> ");
		int option = scan.nextInt();
		switch (option) {
		case 1:Balance.main();
			System.out.println();
			break;
		case 2:DebitAmount.main();
		break;
		case 3:Deposit.main();
		break;
		case 4:Pins.main();
		break;
		case 5:Details.main();
		break;
		case 6:	Insert.main();
		break;
		case 7:
			loop=false;
		break;

		default:
			System.out.println("Invalid Option ");
			System.out.println("Please Choose From Below ");
			break;
		}
		System.out.println();
		System.out.println("*****===== THANK YOU =====*****");
		System.out.println("*****----- [[VISIT AGAIN]] -----*****");
	}
}
}

class DebitAmount{
		public static void main() {
			String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
			String update = "update bank set balance=? where id=? AND mobNumber=?";
			String select = "select * from bank where id=? AND mobNumber=?";
			
			try {
				Connection connection = DriverManager.getConnection(url);
				PreparedStatement ps = connection.prepareStatement(update);
				PreparedStatement ps1 = connection.prepareStatement(select);
				Scanner scan = new Scanner(System.in);
				System.out.println();
				System.out.print("Enter id No : ");
				int id = scan.nextInt();
				System.out.print("Enter Mobile No : ");
				String mobno = scan.next();
				ps.setInt(2, id);
				ps.setString(3, mobno);
				ps1.setInt(1, id);
				ps1.setString(2, mobno);

				ResultSet res = ps1.executeQuery();
				Random r = new Random();
				int otp = r.nextInt(10000);
				if (otp<999) {
					otp+=1000;
				}
				System.out.println("Your OneTimePassword(otp) Is : "+otp);
				System.out.println();
				System.out.print("Enter Otp To Log In : ");
				int input=scan.nextInt();
				if (input==otp) {
					if (res.next()) {
						System.out.println();
						System.out.println("U R Logged In Successfully");
						System.out.println();
						System.out.println("&");
						System.out.println();
						System.out.println("Available Balance : "+res.getString(3)+"/RS");
						long balance =convert(res.getString(3));
						System.out.println();
						System.out.print("Enter Amount To Withdraw : ");
						long wda = scan.nextLong();
						if (wda<=balance) {
							balance-=wda;
							String updb = convert(balance);
							ps.setString(1, updb);
							int num = ps.executeUpdate();
							ResultSet r1 = ps1.executeQuery();
							if (num!=0 && r1.next()) {	
								System.out.println();					
										System.out.println("Available Balance Is :-> "+r1.getString(3)+"/RS");
							}
						}
						else {
							System.out.println();
							System.err.println("Insufficient Balance");
							System.out.print("Re-Enter Amount To Withdraw : ");
							long wda1 = scan.nextLong();
							if (wda1<=balance) {
								balance-=wda1;
								String updb1 = convert(balance);
								ps.setString(1, updb1);
								int num = ps.executeUpdate();
								ResultSet r2 = ps1.executeQuery();
								if (num!=0 && r2.next()) {	
									System.out.println();					
											System.out.println("Available Balance Is : "+r2.getString(3)+"/RS");
								}
							}
							else {
								System.out.println();
								System.err.println("Insufficient Balance");
								
								System.out.println("Thank U");
							}
							
							System.out.println("Thank U");
						}
					} else {
						System.err.println("No Records Found");
						System.out.println("Thank U");
					}
				} else {
					System.out.println("Invalid OTP");
					System.out.println("Repeat Operation");
					System.out.println();
					System.out.print("RE-Enter Otp To Log In : ");
					int input1=scan.nextInt();
					if (input1==otp) {
						if (res.next()) {
							System.out.println();
							System.out.println("U R Logged In Successfully");
							System.out.println();
							System.out.println("&");
							System.out.println();
							System.out.println("Available Balance : "+res.getString(3)+"/RS");
							long balance =convert(res.getString(3));
							System.out.println();
							System.out.print("Enter Amount To Withdraw : ");
							long wda = scan.nextLong();
							if (wda<=balance) {
								balance-=wda;
								String updb = convert(balance);
								ps.setString(1, updb);
								int num = ps.executeUpdate();
								ResultSet r1 = ps1.executeQuery();
								if (num!=0 && r1.next()) {	
									System.out.println();					
											System.out.println("Available Balance Is :-> "+r1.getString(3)+"/RS");
								}
							}
							else {
								System.out.println();
								System.err.println("Insufficient Balance");
								System.out.print("Re-Enter Amount To Withdraw : ");
								long wda1 = scan.nextLong();
								if (wda1<=balance) {
									balance-=wda1;
									String updb1 = convert(balance);
									ps.setString(1, updb1);
									int num = ps.executeUpdate();
									ResultSet r2 = ps1.executeQuery();
									if (num!=0 && r2.next()) {	
										System.out.println();					
												System.out.println("Available Balance Is : "+r2.getString(3)+"/RS");
									}
								}
								else {
									System.out.println();
									System.err.println("Insufficient Balance");
									
									System.out.println("Thank U");
								}
								
								System.out.println("Thank U");
							}
						} else {
							System.err.println("No Records Found");
							System.out.println("Thank U");
						}
					} else {
						System.out.println("Invalid OTP");
						System.out.println("Repeat Operation");
					}
				}
				
				
			} catch (SQLException e) {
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
}
class Deposit{

		public static void main() {
			String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
			String update = "update bank set balance=? where id=? AND mobNumber=?";
			String select = "select * from bank where id=? AND mobNumber=?";
			
			try {
				Connection connection = DriverManager.getConnection(url);
				PreparedStatement ps = connection.prepareStatement(update);
				PreparedStatement ps1 = connection.prepareStatement(select);
				Scanner scan = new Scanner(System.in);
				System.out.println();
				System.out.print("Enter id No : ");
				int id = scan.nextInt();
				System.out.print("Enter Mobile No : ");
				String mobno = scan.next();
				ps1.setInt(1, id);
				ps1.setString(2, mobno);
				ResultSet res = ps1.executeQuery();
				if (res.next()) {
					ps.setInt(2, id);
					ps.setString(3, mobno);

					Random r = new Random();
					int otp = r.nextInt(10000);
					if (otp<999) {
						otp+=1000;
					}
					System.out.println("Your OneTimePassword(otp) Is : "+otp);
					System.out.println();
					System.out.print("Enter Otp To Log In : ");
					int input=scan.nextInt();
					if (input==otp) {
						if (res.next()) {
							System.out.println();
							System.out.println("U R Logged In Successfully");
							System.out.println();
							System.out.println("&");
							System.out.println();
							System.out.println("Available Balance : "+res.getString(3)+"/RS");
							long balance =convert(res.getString(3));
							System.out.println();
							System.out.print("Enter Amount To Deposit : ");
							long depositamt = scan.nextLong();
							//if (wda<=balance) {
								balance+=depositamt;
								String updb = convert(balance);
								ps.setString(1, updb);
								int num = ps.executeUpdate();
								ResultSet r1 = ps1.executeQuery();
								if (num!=0 && r1.next()) {	
									System.out.println();					
											System.out.println("Available Balance Is :-> "+r1.getString(3)+"/RS");
								}
						} else {
							System.out.println("Invalid OTP");
							System.out.println("Repeat Operation");
						}
					}else {
						System.out.println("Invalid Credentials");
					}
					
				}		
			} catch (SQLException e) {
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
}
class Balance{

		public static void main() {
			String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
			String update = "update bank set balance=? where id=? AND mobNumber=?";
			String select = "select * from bank where id=? AND mobNumber=?";
			
			try {
				Connection connection = DriverManager.getConnection(url);
				PreparedStatement ps = connection.prepareStatement(update);
				PreparedStatement ps1 = connection.prepareStatement(select);
				Scanner scan = new Scanner(System.in);
				System.out.println();
				System.out.print("Enter id No : ");
				int id = scan.nextInt();
				System.out.print("Enter Mobile No : ");
				String mobno = scan.next();
				ps.setInt(2, id);
				ps.setString(3, mobno);
				ps1.setInt(1, id);
				ps1.setString(2, mobno);

				ResultSet res = ps1.executeQuery();
				Random r = new Random();
				int otp = r.nextInt(10000);
				if (otp<999) {
					otp+=1000;
				}
				System.out.println("Your OneTimePassword(otp) Is : "+otp);
				System.out.println();
				System.out.print("Enter Otp To Log In : ");
				int input=scan.nextInt();
				if (input==otp) {
					if (res.next()) {
						System.out.println();
						System.out.println("U R Logged In Successfully");
						System.out.println();
						System.out.println("&");
						System.out.println();
						System.out.println("Available Balance : "+res.getString(3)+"/RS");
							}						
							System.out.println("Thank U");
						}
				else {
					System.err.println("Invalid OTP");
					System.out.println();
					System.out.print("Re-Enter Otp To Log In : ");
					int input1=scan.nextInt();
					if (input1==otp) {
						if (res.next()) {
							System.out.println();
							System.out.println("U R Logged In Successfully");
							System.out.println();
							System.out.println("&");
							System.out.println();
							System.out.println("Available Balance : "+res.getString(3)+"/RS");
								}	
						System.out.println();
								System.out.println("Thank U");
							}
					else {
						System.err.println("Invalid OTP");
					}
					
				}
			} catch (SQLException e) {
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
}
class Pins{

	public static void main() {
		Scanner scan = new Scanner (System.in);
		String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
		String s1 = "select * from bank where id=? AND mobNumber=?";
		String pin = "update  srinivasbank.bank set pin=? where id=? AND mobNumber=?";
		
		try {
			Connection connection = DriverManager.getConnection(url);
			//Statement statement = connection.createStatement();
			PreparedStatement ps = connection.prepareStatement(s1);
			PreparedStatement ps1 = connection.prepareStatement(pin);
			System.out.print("Enter Id Number : ");
			int n = scan.nextInt();
			System.out.print("Enter Mobile Number : ");
			String s = scan.next();
			ps.setInt(1, n);
			ps.setString(2, s);
			ps1.setInt(2, n);
			ps1.setString(3, s);
			ResultSet res = ps.executeQuery();
			boolean data=res.next();
			if(data) {
				
			Random r = new Random();
			int otp=r.nextInt(10000);
			if(otp<999) {
				otp+=1000;
			}
			System.out.println("YOUR OTP IS : "+otp);
			System.out.println();
			System.out.print("Enter OTP : ");
			int input=scan.nextInt();
			if(otp==input) {

				System.out.print("Enter 4 Digit Pin To Set : ");
				int newPin = scan.nextInt();
				if (pin(newPin)==4) {
					ps1.setInt(1, newPin);
					int num = ps1.executeUpdate();
					if (num!=0) {
						System.out.println("Pin Changed Successfully");
						}
					}else {

						System.out.print("Re-Enter 4 Digit Pin To Set : ");
						int newPin1 = scan.nextInt();
						if (pin(newPin1)==4) {
							ps1.setInt(1, newPin1);
							int num = ps1.executeUpdate();
							if (num!=0) {
								System.out.println("Pin Changed Successfully");
								}
							}else {
								System.err.println("INVALID PIN");
							}
				}
			}
			else {
				System.err.println("INVALID OTP");
				System.out.println();
				System.out.print("TRY AGAIN RE-Enter OTP :");
				int input1= scan.nextInt();
				if(input1==otp) {

					System.out.print("Enter 4 Digit Pin To Set : ");
					int newPin = scan.nextInt();
					if (pin(newPin)==4) {
						ps1.setInt(1, newPin);
						int num = ps1.executeUpdate();
						if (num!=0) {
							System.out.println("Pin Changed Successfully");
							}
						}else {

							System.out.print("Re-Enter 4 Digit Pin To Set : ");
							int newPin1 = scan.nextInt();
							if (pin(newPin1)==4) {
								ps1.setInt(1, newPin1);
								int num = ps1.executeUpdate();
								if (num!=0) {
									System.out.println("Pin Changed Successfully");
									}
								}else {
									System.err.println("INVALID PIN");
								}
						}
				}else {
					System.err.println("INVALID OTP ");
				}
			}

			}else {
				System.err.println("DATA NOT FOUND");
			}
			} catch (SQLException e) {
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
class Details{

	public static void main() {
		Scanner scan = new Scanner (System.in);
		String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
		String s1 = "select * from bank where id=? AND mobNumber=?";
		
		try {
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(s1);
			System.out.print("Enter Id Number : ");
			int n = scan.nextInt();
			System.out.print("Enter Mobile Number : ");
			String s = scan.next();
			ps.setInt(1, n);
			ps.setString(2, s);
			ResultSet res = ps.executeQuery();
			boolean data=res.next();
			if(data) {
				
			Random r = new Random();
			int otp=r.nextInt(10000);
			if(otp<999) {
				otp+=1000;
			}
			System.out.println("YOUR OTP IS : "+otp);
			System.out.println();
			System.out.print("Enter OTP : ");
			int input=scan.nextInt();
			if(otp==input) {
					System.out.println("*****-----Details Of The User -----*****");
					System.out.println("Your Account Number Is : "+res.getString(5));
					System.out.println("Account Holder Name Is : "+res.getString(2));
					System.out.println("Account Linked Mobile Number Is : "+res.getString(4));
					System.out.println("Account Holder Id Is : "+res.getInt(1));
					System.out.println("Your Account Balance : "+res.getString(3)+"-/RS");
					System.out.println("Branch Name Is : "+res.getString(6));
					System.out.println("*********************************************************");
				}else {
					System.out.println();
					System.out.print("Re-Enter OTP : ");
					int input1=scan.nextInt();
					if(otp==input1) {
						System.out.println("*****-----Details Of The User -----*****");
						System.out.println("Your Account Number Is : "+res.getString(5));
						System.out.println("Account Holder Name Is : "+res.getString(2));
						System.out.println("Account Linked Mobile Number Is : "+res.getString(4));
						System.out.println("Account Holder Id Is : "+res.getInt(1));
						System.out.println("Your Account Balance : "+res.getString(3)+"-/RS");
						System.out.println("Branch Name Is : "+res.getString(6));
						System.out.println("****************************************");					
						}else {
							System.err.println("INVALID OTP");
						}
					
				}
			

			}else {
				System.err.println("DATA NOT FOUND");
			}
			} catch (SQLException e) {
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
class Insert{

		public static void main() {

			Scanner scan = new Scanner(System.in);
			String url = "jdbc:mysql://localhost:3306/srinivasbank?user=root&password=12345";
			String insert = "insert into bank values(?,?,?,?,?,?,?,?)";
			String empCh = "select * from tejm32.emp where empid=?";
			
			try {
				Connection connection = DriverManager.getConnection(url);
			PreparedStatement p = connection.prepareStatement(empCh);
			System.out.print("Enter Employee Id Number : ");
			int idNumber=scan.nextInt();
			p.setInt(1, idNumber);
			ResultSet res1 = p.executeQuery();
			boolean bool = res1.next();
			Statement st = connection.createStatement();
			String lastId = "select * from srinivasbank.bank";
			ResultSet result = st.executeQuery(lastId);
			int id=0;
			String accno = null;
			if(result.next()) {
				result.last();
				id = result.getInt(1);
				id++;
				accno = result.getString(5);
				long acc = convert(accno);
				acc++;
				accno = convert(acc);
			}

			if (bool) {
			System.out.println();
			System.out.println("Now U Can Insert Data InTo Bank");
			System.out.println("Follow Below Steps ");
			
			try {
				PreparedStatement ps = connection.prepareStatement(insert);
				System.out.println();
				System.out.print("Enter Account Holder Name : ");
				String name=scan.next();
				System.out.println();
				System.out.print("Enter Account Balance : ");
				String balance=scan.next();
				System.out.println();
				System.out.print("Enter Account Holder Mobile Number : ");
				String mobNumber=scan.next();
				boolean mob = true;
				if (result.last()) {
					result.beforeFirst();
					while (result.next()) {
						if (result.getString(4).equals(mobNumber)) {
							mob = false;
						}
						
					}
				}
				if (mob) {
					System.out.println();
					System.out.print("Enter Account Pin : ");
					int pin=scan.nextInt();
					System.out.println();
					String branch = "NSVBRANCH";
					String ifsc="NSV00002";
					ps.setInt(1, id);
					ps.setString(2, name);
					ps.setString(3, balance);
					ps.setString(4, mobNumber);
					ps.setString(5, accno);
					ps.setString(6, branch);
					ps.setString(7, ifsc);
					ps.setInt(8, pin);
					int num = ps.executeUpdate();
					if (num!=0) {
						System.out.println("Data inserted Successfully");
						System.out.println(num);
					} else {
						System.out.println();
							System.out.println("Not Inserted");
					}
					
				} else {
					System.out.println();
					System.err.println("Mobile Number Already Linked With Another Account");
					System.out.println("**********----- Please Try Again -----**********");

				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			}else {
				System.err.println("Employee Id Number Not Found");
			}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}public static long convert(String num) {
			long convert = Long.valueOf(num); 
			return convert;
		}
		public static String convert(long num) {
			String convert = String.valueOf(num); 
			return convert;
		}
}
