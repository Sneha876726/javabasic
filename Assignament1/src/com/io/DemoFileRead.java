package com.io;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class DemoFileRead {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
FileReader fr;
BufferedReader br;
try {
	fr = new FileReader("c:\\vijay\\test.txt");
	br = new BufferedReader(fr);
	//read the first line
	String data = br.readLine();
	while(data !=null) {
		System.out.println(data);
		data = br.readLine();
				
	}
	

} catch (FileNotFoundException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
catch(IOException io) {
	io.printStackTrace();
}

	}

}
