package JavaOopsTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Jdbc {
	String url="jdbc:mysql://localhost:3306/products";
	String username="root";
	String password="1234";
	
	public Connection product() {
		Connection conn=null;
		 try {
		 conn=DriverManager.getConnection(url,username,password);
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
		System.out.println(e.getMessage());
		 }
			return conn;
	}

    String sql = "SELECT * FROM student";

    Jdbc db=new Jdbc();
    Connection conn=db.product();
    public void retrieval() {
    PreparedStatement ps;
	try {
		ps = conn.prepareStatement(sql);
	    ResultSet rs = ps.executeQuery();

	    while (rs.next()) {
	        System.out.println(rs.getInt(1));
	        System.out.println(rs.getString(2));
	    }
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}


} 

}



