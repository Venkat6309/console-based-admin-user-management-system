
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ResultSet rs;
    static PreparedStatement ps;
    static Connection con;
    static Long cno = null;
    static String cname = null;
    static String cEmail = null;
    static int cotp;

    public static void main(String[] args) {
        Mainpage();
    }
//    Main page 
    public static void Mainpage() {
        System.out.println("\u001B[94m\u001b[1m<========== Main page ==========>\u001B[0m");
        System.out.println(" 1. Admin access ");
        System.out.println(" 2. User access ");
        System.out.println(" 3. Exit ");
        System.out.println("Select one option :");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                AdminPage();
                break;
            case 2:
                userAccess();
                break;
            case 3:
                System.out.println("Exit");
                System.exit(0);
                break;
            default:
                System.out.println("\u001B[31m" + "Invalid option selected..." + "\u001B[0m");
                Mainpage();

        }

    }
    

    //  Admin Block or Admin Logins 
    
    public static void AdminPage() {
    	    System.out.println("\u001B[94m\u001b[1m<========== Admin Login ==========>\u001B[0m");
    		System.out.println("1. Create Account ");
    		System.out.println("2. Admin Login");
    		System.out.println("3. Back");
    		System.out.println("Enter your option :");
    		int cho=sc.nextInt();
    		switch(cho) {
    		case 1:
    			AdminAccount();
    			break;
    		case 2:
    			Adminchoice();
    			break;
    		case 3:
    			Mainpage();
    			break;
    		}
    }
    
//    Admin Login using email , password and OTP
    
    public static void AdminLogin() {
    		System.out.println("\u001B[94m\u001b[1m<========== Admin Login Details ==========>\u001B[0m");
    		System.out.println("Enter your Email: ");
    		String email=sc.next();
    		System.out.println("Enter your password");
    		String pass=sc.next();
    		try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				con=DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
				ps=con.prepareStatement("select email,password,otp from accountdetails where email=?");
				ps.setString(1,email);
				rs=ps.executeQuery();
				String DBemail=null;
				String DBpass=null;
				int DBotp = 0;
				while(rs.next()) {
					DBemail=rs.getString(1);
					DBpass=rs.getString(2);
					DBotp=rs.getInt(3);
				}
				
				if(DBotp != 0) {
					System.out.println("Enter OTP : "+DBotp);
					int UsOtp=sc.nextInt();
					if(DBemail.equals(email) && DBpass.equals(pass) && DBotp==UsOtp) {
						System.out.println();
						System.out.println("\u001B[32m" + "Admin Login Succesfully.. " + "\u001B[0m");
						AdminModifications(); //login succesfull then go to AdminModifications page
					}
					else {
						System.out.println("\u001B[31m"+"Invalid Admin Credentials.Try Again !"+"\u001B[0m");
						AdminLogin();    //We have an account and we are entering wrong data (or)
										//Invalid details entered then it give redirect to same page for login
					}
				}
				else {
					System.out.println("\u001B[31m" + "Invalid Credentails ,Please check and Try again !" + "\u001B[0m");
					Adminchoice(); //In this case account also not created on that details and otp also not created for
									// for that cases it will redirect to admin choice page in that admin choose continue or back
				}
				
				
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    		
    }
    
    public static void Adminchoice() {
    	System.out.println("\u001B[94m\u001b[1m<===============================>\u001B[0m");
    	System.out.println("1. Continue to login");
    	System.out.println("2. Back to Admin page");
    	System.out.println("Select one option :");
    	int n=sc.nextInt();
    	switch(n) {
    	case 1: 
    		AdminLogin();  // Admin login page redirects to this page and select the options 
    						// option 1 redirect to the login page and we give valid details 
    		break;
    	case 2:
    		AdminPage();  // We are a new user then we will go back to the admin panel page 
    						// in that some feautures like create account login ..
    		break;
    	default:
			System.out.println("\u00B1[31m"+"Invalid option selected"+"\u00B1[0m");
			Adminchoice();  // we are selecting the invalid option then it will redirect to same page 
			break;
    	}
  }
//    Admin modifications or admin things admin only do some tasks
    public static void AdminModifications() {
    		System.out.println("\u001B[94m\u001b[1m<========== Admin Panel ==========>\u001B[0m");
    		System.out.println("1. Update User");
    		System.out.println("2. Delete User ");
    		System.out.println("3. Show All Users");
    		System.out.println("4. Back to logins");
    		System.out.println("5. Exit to main");
    		System.out.println("Select one Option: ");
    		int modifyChoice=sc.nextInt();
    		switch(modifyChoice) {
    		case 1:
    			Updateuser(); //in this admin can change any persons data
    			AdminModifications();
    			break;
    		case 2:
    			Deleteuser();  //In this admin can delete any user with out asking that person
    			AdminModifications();
    			break;
    		case 3:
    			ShowAllUsers(); //Admin will see the login history or all profiles
    			AdminModifications();
    			break;
    		case 4:
    			AdminPage();   //This page redirects to logins page for any other login or create account
    			break;
    		case 5:
    			Mainpage();   //It will re directs to Home page 
    			break;
    		
    		default:
    			System.out.println("\u00B1[31m"+"Invalid option selected"+"\u00B1[0m");
    			AdminModifications();  //Invalid option selected then the user will redirects to same page
    			break;
    			
    		}
    }
    
//    Deleting from admin side
    
    public static void Deleteuser() {
    	System.out.println("\u001B[94m\u001b[1m<========== Admin Delete access ==========>\u001B[0m");
    	System.out.println("Deletion based on :");
	    System.out.println("1.username");
	    System.out.println("2.email");
	    int Updatechoice=sc.nextInt();
	    String column = null;
	    if(Updatechoice==1) column="username";
	    else if(Updatechoice==2) column="email";
	    else System.out.println("Invalid based condition");
        try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
                PreparedStatement ps = con.prepareStatement("delete from accountdetails where "+column+" = ?");
                
				System.out.println("Enter the " + column + " to Deletion : ");
		        String value = sc.next();
		        ps.setString(1, value);
                 
                int del = ps.executeUpdate();  // it gives the boolean value based on that the deletion is done or not we know
                								  // in this case deletion is occured then it will give 1
                if (del > 0) {
                    System.out.println("\u001B[32mAccount deleted successfully.\u001B[0m");
                } else {
                    System.out.println("\u001B[31m"+"Deletion failed"+"\u001B[0m");
                }
            } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
    
//    Admin update method
    public static void Updateuser() {
    		System.out.println("\u001B[94m\u001b[1m<========== Admin update access ==========>\u001B[0m");
    	    System.out.println("Update based on :");
    	    System.out.println("1.username");
    	    System.out.println("2.email");
    	    int Updatechoice=sc.nextInt();
    	    String column = null;
    	    if(Updatechoice==1) column="username";
    	    else if(Updatechoice==2) column="email";
    	    else System.out.println("Invalid based condition");
    	    try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				con=DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
				ps=con.prepareStatement("Update accountdetails set no=?,username=?,email=?,password=? where "+column+"=?");
				System.out.println("Enter new no ");
				Long no=sc.nextLong();
				System.out.println("Enter new username ");
				String user=sc.next();
				System.out.println("Enter new email ");
				String email=sc.next();
				System.out.println("Enter new password ");
				String pass=sc.next();
				ps.setLong(1,no);
				ps.setString(2,user);
				ps.setString(3, email);
				ps.setString(4, pass);
				System.out.println("Enter the " + column + " to update: ");
		        String value = sc.next();
		        ps.setString(5, value);
		        int rows = ps.executeUpdate();	// it gives the boolean value based on that the deletion is done or not we know
		        									// in this case updation is occured then it will give 1
		        if (rows > 0)         
		            System.out.println("\u001B[32mUpdated data successfully.\u001B[0m");
		        else
		            System.out.println("\u001B[31m"+"No data is there in that given " + column + ".\u001B[0m");
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    }
    
//    Admin view all logins
    
    public static void ShowAllUsers() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
            ps = con.prepareStatement("select * from accountdetails");
            rs = ps.executeQuery();
            System.out.println();
            System.out.println("\u001B[95m\u001b[1m<================ Profile ================>\u001B[0m");
            while (rs.next()) {
            		
                System.out.println(
                        "Mobile number: " + rs.getLong("no") + "\n" +
                                "UserName  : " + rs.getString("username") + "\n" +
                                "Email id : " + rs.getString("email") + "\n" +
                                "Password : " + rs.getString("password")
                );
                System.out.println("\u001B[32m"+"<========================================>"+"\u001B[0m");
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
//    user Access Block 
    public static void userAccess() {
        System.out.println("\u001B[94m\u001b[1m<========== User Access page ==========>\u001B[0m");
        System.out.println("1. Create Account ");
        System.out.println("2. Login ");
        System.out.println("3. Back ");
        System.out.println("4. Exit ");
        System.out.println("Select one option :");
        int userChoice = sc.nextInt();
        switch (userChoice) {
            case 1:
                createAccount(); //In this user can create an account
                break;
            case 2:
                login();   //In this user have an account by using that details he will login
                break;
            case 3:
                Mainpage();  // Go to the home page
                break;
            case 4:
                System.out.println("Exit...");  // It will return from application
                return;
            default:
                System.out.println("\u001B[31m" + "invalid option is selected Try Again.. " + "\u001B[0m");
                userAccess(); //invalid option selected then user redirects to same page
        }
    }
//    Account create method selection
    public static void AdminAccount() {
        System.out.println("\u001B[94m\u001b[1m<=======================>\u001B[0m");
        System.out.println("1. Continue");
        System.out.println("2. Back");
        System.out.println("Select one option :");
        int accountChoice = sc.nextInt();
        switch (accountChoice) {
            case 1:
                accountCreating(); //1. we continue to creating account
                break;
            case 2:
                AdminLogin(); //2. we go for the useracces page
                break;
            default:
                System.out.println("\u001B[31m" + "invalid option is selected Try Again.. " + "\u001B[0m");
                createAccount(); //invalid option selected then user redirects to same page
        }
    }
    public static void createAccount() {
        System.out.println("\u001B[94m\u001b[1m<========== Creating account ==========>\u001B[0m");
        System.out.println("1. Continue");
        System.out.println("2. Back");
        System.out.println("Select one option :");
        int accountChoice = sc.nextInt();
        switch (accountChoice) {
            case 1:
                accountCreating(); //1. we continue to creating account
                break;
            case 2:
                userAccess(); //2. we go for the useracces page
                break;
            default:
                System.out.println("\u001B[31m" + "invalid option is selected Try Again.. " + "\u001B[0m");
                createAccount(); //invalid option selected then user redirects to same page
        }
    }
//		account creating
    public static void accountCreating() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
            ps = con.prepareStatement("insert into accountdetails values(?,?,?,?,?)");
            System.out.println("Creating account");
            System.out.println("Enter Mobile Number: ");
            Long no = sc.nextLong();
            ps.setLong(1, no);
            System.out.println("Enter UserName : ");
            String user = sc.next();
            ps.setString(2, user);
            System.out.println("Enter Email : ");
            String email = sc.next();
            ps.setString(3, email);
            System.out.println("Enter password: ");
            String password = sc.next();
            ps.setString(4, password);
            int otp = otpGenerate();
            ps.setInt(5, otp);
            
//            The below method validation is redirects to the verification block in that we check
//             ->we check Based on that number ,email any account is active or not
//             ->if it is active then user got one msg that is account already exist
//             ->if No then it will create account based on the given details

            if (validation(no, email, password)) {   
                System.out.println("OTP is :" + otp);
                ps.executeUpdate();
                System.out.println("\u001B[32m" + "Account created Succesfully.. " + "\u001B[0m");//green
            } else {
                System.out.println("\u001B[31m" + "Account Already Exist ! Please Login  " + "\u001B[0m"); //red
            }
            
//            After that account is created then we select where we go either admin or user login
            System.out.println("\u001B[94m\u001b[1m<======================>\u001B[0m");
            System.out.println("Enter Which login you want :");
            System.out.println("1. Admin Login");
            System.out.println("2.User Login");
            System.out.println();
            System.out.println("Select one option");
            int l=sc.nextInt();
            switch(l) {
            case 1:
            		AdminLogin(); //it redirects to Admin login page
            		break;
            case 2:
            		login();  // it will redirects to the user login page
            		break;
            }
            		
        } catch (ClassNotFoundException | SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        finally {
            try {
                if (ps != null) 
                	ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (con != null) 
                	con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }


        }
    }

    //  Validation checking for the create account
    private static boolean validation(Long no, String email, String password) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
            PreparedStatement ps = con.prepareStatement("select no,email,password from accountdetails");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                if (rs.getLong(1) == no || rs.getString(2).equals(email)) {
                    return false;
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        return true;
    }

    //  OTP generation

    public static int otpGenerate() {
        Random rand = new Random();
        int val = rand.nextInt(9000) + 1000; 
        return val;						   //(9000) + 1000 because we want only 4 digits that's why we write this
        									  // rand.nextInt(9000) it will give values from 0-9000 after that we add 1000 to it
        										// it will give perfect 4 digit number only
        
    }

    //  User Login page

    public static void login() {
        System.out.println("\u001B[94m\u001b[1m<========== User Login ==========>\u001B[0m");
        System.out.println("1. mobile / OTP / UserName ");
        System.out.println("2. Email && password ");
        System.out.println("3. Back ");
        System.out.println("Select one option :");
        int loginChoice = sc.nextInt();

        switch (loginChoice) {
            case 1:
                mobile_otp_user();  //login based on the mobile /otp and username
                break;
            case 2:
                email_password();   // login based on email and password
                break;
            case 3:
                userAccess();      //Redirect the userpage that contains create account , login
                break;
            default:
                System.out.println("\u001B[31m" + "invalid option is selected Try Again.. " + "\u001B[0m");
                login();  //invalid option selected then user redirects to same page
        }

    }

    //  Login with mobile/otp/user

    public static void mobile_otp_user() {
    	        System.out.println("\u001B[32m"+"<============== User Login With mobile/OTP/user  =============>"+"\u001B[0m");
        try {
        	    System.out.println("Enter your Mobile no: ");
            long no = sc.nextLong();
            System.out.println("Enter username :");
            String user = sc.next();
        	    Class.forName("com.mysql.cj.jdbc.Driver");
        		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
            ps = con.prepareStatement("select no,username,email,otp from accountdetails where no=?");
            ps.setLong(1, no);
            rs = ps.executeQuery();
            int DBotp=0;
            Long DBno = null;
            String DBuser = null;
            String DBEmail=null;
            while(rs.next()) {
            		DBno=rs.getLong(1);
            		DBuser=rs.getString(2);
            		DBEmail = rs.getString(3);
            		DBotp=rs.getInt(4);
            }     
            System.out.println("Enter otp :"+DBotp);
            int UserOtp=sc.nextInt();
//            rs.beforeFirst();
                if (DBno== no && DBuser.equals(user) && DBotp == UserOtp) {
                    System.out.println("\u001B[32m" + "Your are succesfully login..." + "\u001B[0m");
                    cno = DBno;   //we know the current user details that is helpful in the user modifications
                    cname = DBuser;
                    cEmail = DBEmail;
                    cotp = DBotp;
                    userServices(cno, cname, cotp);   //it will redirects to the user service block
            }
            System.out.println("\u001B[31m" + "Invalid Credentials Try again.." + "\u001B[0m");
            login();  //invalid option selected then user redirects to same page
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }

    }

    //  Login with email & password

    public static void email_password() {
    		System.out.println("\u001B[94m\u001b[1m"+"<============ User Login with Email/Password ============>"+"\u001B[0m");
        System.out.println("Enter Email id: ");
        String email = sc.next();
        System.out.println("Enter Password: ");
        String password = sc.next();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
            ps = con.prepareStatement("select no,username,email,password from accountdetails where email=?");
            ps.setString(1,email);
            rs = ps.executeQuery();
            while (rs.next()) {

                if (rs.getString(3).equals(email) && rs.getString(4).equals(password)) {
                    System.out.println("\u001B[32m" + "Your are succesfully login.." + "\u001B[0m");
                    cno = rs.getLong(1);
                    cname = rs.getString(2);
                    cEmail = rs.getString(3);
                    userServices(cno, cname, 0);
    
                }

            }

            System.out.println("\u001B[31m" + "Invalid Credentials or Password Try again.." + "\u001B[0m");
            login(); //invalid option selected then user redirects to same page

        } catch (ClassNotFoundException | SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {
            	// TODO Auto-generated catch block
                e.printStackTrace();
            }
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
            	// TODO Auto-generated catch block
                e.printStackTrace();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
            	// TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

    }

    //  After login user services
    public static void userServices(Long cno2, String cname2, int cotp2) {
        System.out.println("\u001B[94m\u001b[1m<========== User Services ==========>\u001B[0m");
        System.out.println("Logged in as: " + cname2);
        System.out.println("1. Update ");
        System.out.println("2. Delete ");
        System.out.println("3. View Details ");
        System.out.println("4. Logout ");
        while (true) {   //loop terminates only we press exit option then only it will terminate
            System.out.print("Select option: ");
            int userChoice = sc.nextInt();
            switch (userChoice) {
                case 1:
                    updateAccount(cno2, cname2, cotp2);
                    break;
                case 2:
                    deleteAccount(cno2, cname2, cotp2);
                    Mainpage();
                    break;
                case 3:
                    viewDetails(); // uses global cname
                    break;
                case 4:
                    System.out.println("Logout");
                    cno = null;
                    cname = null;
                    cEmail = null;
                    cotp = 0;
                    return;
                default:
                    System.out.println("\u001B[31mInvalid option. Try again.\u001B[0m");
            }
        }
    }

    // updating Details
    public static void updateAccount(Long cno2, String cname2, int cotp2) {
        
        System.out.println("Select which field to update for user '" + cname2 + "':");
        System.out.println("1. Mobile number");
        System.out.println("2. Email id");
        System.out.println("3. Username");
        System.out.println("4. Password");
        int ch = sc.nextInt();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            switch (ch) {
                case 1: // update mobile number
                    System.out.print("Enter new mobile number: ");
                    long newNo = sc.nextLong();
                    Connection con = null;
                    PreparedStatement ps1 = null;
                    try {
                        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
                        ps1 = con.prepareStatement("update accountdetails set no = ? WHERE username = ?");
                        ps1.setLong(1, newNo);
                        ps1.setString(2, cname2);
                        int val = ps1.executeUpdate();
                        if (val > 0) {
                            System.out.println("\u001B[32mNumber updated successfully.\u001B[0m");
                            cno = newNo;
                        } else {
                            System.out.println("\u001B[31mUpdate failed.\u001B[0m");
                        }

                    } catch (SQLException e) {
                        System.out.println("Error while updating: " + e.getMessage());
                    } finally {
                        try { 
                        		if (ps1 != null) 
                        			ps1.close(); 
                        		} catch (SQLException e) {
                        	e.printStackTrace();
                        	}
                        try { if (con != null) con.close(); } catch (SQLException e) {e.printStackTrace();}
                    }

                    break;

                case 2: // update email
                    System.out.print("Enter new email: ");
                    String newEmail = sc.next();
                    Connection con2 = null;
                    PreparedStatement ps2 = null;
                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        con2 = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
                        ps2 = con2.prepareStatement("update accountdetails set email = ? where username = ?");
                        ps2.setString(1, newEmail);
                        ps2.setString(2, cname2);
                        int updated = ps2.executeUpdate();
                        if (updated > 0) {
                            System.out.println("\u001B[32m"+"Email updated successfully"+"\u001B[0m");
                            cEmail = newEmail;
                        } else {
                            System.out.println("\u001B[31mUpdate failed.\u001B[0m");
                        }
                    } catch (ClassNotFoundException | SQLException e) {
                        e.printStackTrace();
                    } finally {
                        try { 
                        	if (ps2 != null) 
                        		ps2.close(); 
                        	} catch (SQLException e) {
                        		e.printStackTrace();
                        }
                        try { if (con2 != null) con2.close(); } catch (SQLException e) {e.printStackTrace();}
                    }
                    break;


                case 3: // update username
                    System.out.print("Enter new username: ");
                    String newUser = sc.next();
                  
                    Connection con3 = null;
                    PreparedStatement ps3 = null;
                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        con3 = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
                        ps3 = con3.prepareStatement("update accountdetails set username = ? where username = ?");
                        ps3.setString(1, newUser);
                        ps3.setString(2, cname2);
                        int updated = ps3.executeUpdate();
                        if (updated > 0) {
                            System.out.println("\u001B[32mUsername updated successfully.\u001B[0m");
                            cname = newUser; // update global session username
                        } else {
                            System.out.println("\u001B[31mUpdate failed.\u001B[0m");
                        }
                    } catch (ClassNotFoundException | SQLException e) {
                        e.printStackTrace();
                    } finally {
                        try { if (ps3 != null) ps3.close(); } catch (SQLException ignored) {}
                        try { if (con3 != null) con3.close(); } catch (SQLException ignored) {}
                    }
                    break;


                case 4: // update password
                    System.out.print("Enter new password: ");
                    String newPass = sc.next();
                    
                    Connection con4 = null;
                    PreparedStatement ps4 = null;
                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        con4 = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
                        ps4 = con4.prepareStatement("update accountdetails set password = ? where username = ?");
                        ps4.setString(1, newPass);
                        ps4.setString(2, cname2);
                        int upt = ps4.executeUpdate();
                        if (upt > 0) {
                            System.out.println("\u001B[32mPassword updated successfully.\u001B[0m");
                        } else {
                            System.out.println("\u001B[31mUpdate failed.\u001B[0m");
                        }
                    } catch (ClassNotFoundException | SQLException e) {
                        e.printStackTrace();
                    } finally {
                        try {
                        	if (ps4 != null) ps4.close(); 
                        	} catch (SQLException e) 
                        {
                        		e.printStackTrace();
                        }
                        try { 
                        	if (con4 != null) con4.close();
                        	} catch (SQLException e) {
                        	e.printStackTrace();
                        }
                    }
                    break;


                default:
                    System.out.println("\u001B[31mInvalid choice.\u001B[0m");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // delete account from user
    public static void deleteAccount(Long cno2, String cname2, int cotp2) {
        try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
                 PreparedStatement ps = con.prepareStatement("delete from accountdetails where username = ?");
                ps.setString(1, cname2);
                int del = ps.executeUpdate();
                if (del > 0) {
                    System.out.println("\u001B[32mAccount deleted successfully.\u001B[0m");
                    cname = null;
                    cno = null;
                    cEmail = null;
                    cotp = 0;
                } else {
                    System.out.println("\u001B[31m"+"Deletion failed (no rows affected)"+"\u001B[0m");
                }
            }
            catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
    }
    }
    // view details for user
    public static void viewDetails() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/account?user=root&&password=Venkat@1124");
            ps = con.prepareStatement("select * from accountdetails where username=?");
            ps.setString(1, cname);
            rs = ps.executeQuery();
            System.out.println();
            System.out.println("\u001B[95m\u001b[1m<========== profile ==========>\u001B[0m");
            while (rs.next()) {
            		
                System.out.println(
                        "Mobile number: " + rs.getLong("no") + "\n" +
                                "UserName  : " + rs.getString("username") + "\n" +
                                "Email id : " + rs.getString("email") + "\n" +
                                "Password : " + rs.getString("password")
                );
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
