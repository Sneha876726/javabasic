package com.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadId {
	FileReader fr;
	BufferedReader br;
	String getid(){
	String data="";
	try
	{
		 fr=new FileReader("ID.TXT");
		 br=new BufferedReader(fr);
	 
		 
		 data=br.readLine();
		System.out.println(data);
		 
	}
	catch(Exception e)
	{
		 e.printStackTrace();
	} 
	finally {
		try {
			br.close();

		}catch(IOException e) {
			e.printStackTrace();
		
		}
	}
	return data;
	
	
}
}