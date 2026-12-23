package jdbc_Task;
import java.sql.*;

public class Database_connection {
	String url="jdbc:mysql://localhost:3306/college_db";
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
		students obj1=new students();
		Employee obj2=new Employee();
//		obj2.employeetable();
		obj2.employeeinsert();
//		obj1.createtable();
//		obj1.insertdata();
		}
}
