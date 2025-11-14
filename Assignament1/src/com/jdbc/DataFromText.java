package com.jdbc;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.util.db.MySqlDbConn;

public class DataFromText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection conn;
		MySqlDbConn ds=new MySqlDbConn();
		conn=ds.getMyConnection();
		String text_file="C:\\Users\\HP\\Documents\\data\\customer.txt.txt ";
		
		try {
			BufferedReader br=new BufferedReader(new FileReader(text_file));
			PreparedStatement ps=conn.prepareStatement("insert into customer values(?,?)");
			
			conn.setAutoCommit(false);
			System.out.println("Starting file load...");
			
			String line;
			int count=0;
			
			while((line=br.readLine())!=null) {
	            System.out.println("Reading: " + line); // 👈 Debug line

				String[] parts=line.split(",");
				int id=Integer.parseInt(parts[0].trim());
				String name=parts[1].trim();
				
				ps.setInt(1, id);
				ps.setString(2, name);
				ps.addBatch();
				
				count++;
				
			}
			ps.executeBatch();
			conn.commit();
			
			System.out.println("File data loaded succesfully "+count);
			
			}catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
				try {
					conn.rollback();
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
			}

	}

}
