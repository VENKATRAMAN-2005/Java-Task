package jdbc_Task;


import java.sql.*;
import java.util.Scanner;


public class Producttable {
	String create = "CREATE TABLE product ("
	        + "productid INT PRIMARY KEY, "
	        + "productname VARCHAR(100), "
	        + "price DOUBLE, "
	        + "quantity INT"
	        + ")";

 
 Product_connection call=new Product_connection();
 Connection conn=call.connection();
 Scanner sc=new Scanner(System.in);
 public void producttable() {
 try {
	System.out.println(create);
	 Statement st=conn.createStatement();
	 st.executeUpdate(create);
	 System.out.println("Table is created");
 }
 catch(SQLException e){
	 System.out.println(e.getMessage());
 }

 }
 
 String inserted="insert into product(productid,productname,price,quantity) values(?,?,?,?)";
 
 public void insertproduct() {
	 System.out.println("enter the product id:");
	 int productid=sc.nextInt();
	 sc.nextLine();
	 System.out.println("enter the product name:");
	 String productname=sc.nextLine();
	 System.out.println("enter the price:");
	 Double price=sc.nextDouble();
	 System.out.println("enter the quanity:");
	 int quantity=sc.nextInt();
	 try {
	
	 PreparedStatement ps=conn.prepareStatement(inserted);
	 ps.setInt(1,productid);
	 ps.setString(2,productname);
	 ps.setDouble(3, price);
	 ps.setInt(4, quantity);
	 int row=ps.executeUpdate();
	 if(row>0) {
		 System.out.println(row+"row added");
	 }
	 }
	 catch(SQLException e){
		 System.out.println(e.getMessage());
	 }
 }

}
