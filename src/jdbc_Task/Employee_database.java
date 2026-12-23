package jdbc_Task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Employee_database {
	String url="jdbc:mysql://localhost:3306/company_db";
	String username="root";
	String password="maha";
	
	public Connection connection() {
		Connection conn=null;
		 try {
		 conn=DriverManager.getConnection(url,username,password);
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		 }
			return conn;
	}
public static void main(String[]args) {
	
	Employee obj=new Employee();
//	obj.employeetable();
	obj.employeeinsert();
}
}
