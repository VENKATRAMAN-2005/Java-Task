package jdbc_Task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Product_connection {
	String url="jdbc:mysql://localhost:3306/shopping_db";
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
	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Producttable obj=new Producttable();
//  obj.producttable();
  obj.insertproduct();
	}

}
