package com.jdbc;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.util.db.MySqlDbConn;

public class Demo_Stat_BulkOprs {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection conn;
		Statement st;
		MySqlDbConn ds=new MySqlDbConn();
		conn=ds.getMyConnection();
		//set the auto commit feature to false
		
		try {
			conn.setAutoCommit(false);
		st=conn.createStatement();

		/*st.addBatch("insert into customer values(44,'spe')");
		st.addBatch("insert into customer values(55,'spe')");
		st.addBatch("insert into customer values(66,'spe')");*/
		
		st.addBatch("insert into customer values(99,'spe')");
		st.addBatch("update customer set cust_name='updated_name1' where cust_id=99");
		st.addBatch("delete from customer where cust_id=44");

		//
		st.executeBatch();
		//
		conn.commit();
		System.out.println("✅ Bulk operation executed and committed successfully!");
	}
	catch(Exception e) {
		//e.printStackTrace();
		try {
			conn.rollback();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		}
	finally {
			try {
				conn.commit();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

}
}
}


