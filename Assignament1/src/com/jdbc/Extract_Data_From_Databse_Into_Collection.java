package com.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.util.db.MySqlDbConn;

public class Extract_Data_From_Databse_Into_Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		List<Customer> customers=new ArrayList<>();
		try {
		Connection conn=new MySqlDbConn().getMyConnection();
		Statement st=conn.createStatement();
		ResultSet rs=st.executeQuery("select * from customer ");
		
		while(rs.next()) {
			int id=rs.getInt("cust_id");
			String name=rs.getString("cust_name");
			customers.add(new Customer(id,name));
		}
		customers.forEach(System.out::println);
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

	
}

class Customer{
	int id;
	String name;
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}
	
}