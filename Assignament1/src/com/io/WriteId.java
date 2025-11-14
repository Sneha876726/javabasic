package com.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class WriteId {
	
	FileWriter fw;
	ReadId r1=new ReadId();
	String id ="";
	void writeId(String id)
	{
	try
	{
		fw=new FileWriter("ID.TXT");
		fw.write(id);
		
	
		
 }catch(Exception e) {
		e.printStackTrace();
	}finally
	{
		try {
			//fr.close();
			fw.close();
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
}
	

}