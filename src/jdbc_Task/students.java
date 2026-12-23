package jdbc_Task;

import java.sql.*;
import java.util.Scanner;

public class students {

	String table="create table student("
			+ "id int primary key, "
			+"name varchar(50), "
			+ "age int, "
			+ "course varchar(50)"
			+ ")";
	
	Database_connection data=new Database_connection();
	Connection conn=data.connection();
	Scanner sc=new Scanner(System.in);
	 public void createtable(){
		 try {
			 System.out.println(table);
			Statement st=conn.createStatement();
			st.executeUpdate(table);
			System.out.println("Table is Created");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
	System.out.println("Table is already created");
		}
	 }
	 
	 String insert="insert into student(id,name,age,course) values(?,?,?,?)";
	 
	 public void insertdata() {
		 System.out.println("Enter your id:");
		int id= sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter your name:");
		 String name =sc.nextLine();
		 System.out.println("Enter your age:");
		 int age=sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter your course");
		 String course=sc.nextLine();
			 try {
		
				PreparedStatement ps=conn.prepareStatement(insert);
				ps.setInt(1,id);
				ps.setString(2, name);
				ps.setInt(3, age);
				ps.setString(4, course);
				int row=ps.executeUpdate();
				if(row>0) {
					System.out.println(row+"student inserted successfully");
				}
			 } 
	 
			 catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }		 
	 }
}
