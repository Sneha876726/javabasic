package com.jdbc;


import java.sql.Connection;
import java.sql.Statement;

import com.mysql.cj.jdbc.MysqlDataSource;
import com.util.db.MySqlDbConn;

public class Demojdbcstatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Statement st;
		String qry="insert into customer values(5,'java')";
		Connection conn;
		//MysqlDataSource ds;
		try {
			
	           /*ds= new MysqlDataSource();
		            //injecting the details of the db
				ds.setUser("root");//default username
		        ds.setPassword("root");
		        ds.setServerName("localhost");//127.0.0.1
		        ds.setDatabaseName("db_j2ee");
		        ds.setPort(3306);
		             //get the connection 
		        conn =ds.getConnection();*/
			       MySqlDbConn ds=new MySqlDbConn();
			       conn=ds.getMyConnection();
			
			          //Connection conn = MySqlDbConn.getMyConnection();

			
		              //embed the sql query
		        st = conn.createStatement();
		              //execute the query
		        int row = st.executeUpdate(qry);
		        
		        if(row>0)
		        	System.out.println("success");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
