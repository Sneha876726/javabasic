package com.jdbc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.util.db.MySqlDbConn;
public class DemoInsert_PS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection conn;
		PreparedStatement prp;
		String qry="insert into customer value(?,?)";
		
		MySqlDbConn ds=new MySqlDbConn();
		conn=ds.getMyConnection();
		try {
		prp=conn.prepareStatement(qry);
		//
		prp.setInt(1, Integer.parseInt(args[0]));
		prp.setString(2, args[1]);
		int row=prp.executeUpdate();
		if(row>0)
			System.out.println("sucessful");
	
	}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
