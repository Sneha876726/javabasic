package com.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.util.db.MySqlDbConn;

public class Demo_RS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection conn;
		PreparedStatement prp;
		String qry="select * from customer";
		
		MySqlDbConn ds=new MySqlDbConn();
		conn=ds.getMyConnection();
		try {
		prp=conn.prepareStatement(qry);
		ResultSet rs = prp.executeQuery();
		while(rs.next()) {
			System.out.println("id is" +rs.getInt(1));
			System.out.println("name is : "+rs.getString(2));
		}
	}
	catch(Exception e) {
		e.printStackTrace();
	}
}
}