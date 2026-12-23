package jdbc_Task;

import java.sql.*;
import java.util.Scanner;

public class Employee {	
	String table="create table employee("
			+ "emp_id int primary key, "
			+ "emp_name varchar(50), "
			+ "salary double, "
			+ "department varchar(50)"
			+ ")";
	
	Employee_database emp=new Employee_database();
	Connection conn=emp.connection();
  Scanner sc=new Scanner(System.in);
  
  public void employeetable(){
   try {
    System.out.println(table);
	Statement st=conn.createStatement();
	st.executeUpdate(table);
	System.out.println("Table is created");
} catch (SQLException e) {
	// TODO Auto-generated catch block
System.out.println("Table is already created");
}
}
  
  String insert="insert into employee(emp_id,emp_name,salary,department) values(?,?,?,?) ";
  
public void employeeinsert() {
	System.out.println("Enter emp id");
	int id=sc.nextInt();
	sc.nextLine();
	System.out.println("Enter emp name");
	String name=sc.nextLine();
	System.out.println("Enter emp salary");
	Double salary=sc.nextDouble();
	sc.nextLine();
	System.out.println("Enter emp department");
	String department=sc.nextLine();
	try {
		PreparedStatement ps=conn.prepareStatement(insert);
        ps.setInt(1, id);
        ps.setString(2,name);
        ps.setDouble(3, salary);
        ps.setString(4, department);
        int row=ps.executeUpdate();
        if(row>0) {
        	System.out.println(row+"row inserted");
        }
	} 
	catch (SQLException e) {
		// TODO Auto-generated catch block
	System.out.println("Insertion failed");
	}
}
}

