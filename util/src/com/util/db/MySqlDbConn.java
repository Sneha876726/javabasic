package com.util.db;

import java.sql.Connection;
import java.sql.SQLException;

import com.mysql.cj.jdbc.MysqlDataSource;


public  class MySqlDbConn {
  static // think of static  as an assignament her for the initialization
	
	
	Connection conn;
	static MysqlDataSource ds;
	public MySqlDbConn() {
	ds= new MysqlDataSource();
	//injecting the details of the db
			/*ds.setUser("root");//default username
	        ds.setPassword("root");
	        ds.setServerName("localhost");//127.0.0.1
	        ds.setDatabaseName("db_j2ee");
	        ds.setPort(3306);*/
}
	
	
	public static Connection getMyConnection(){
		try {
			conn=ds.getConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conn;
	}
}
