package com.io;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileWriteSignup {
	FileWriter fw;
	BufferedReader br;
	InputStreamReader isr;
	ReadId r1=new ReadId();
	WriteId w1=new WriteId();
	//String id =r1.getid();

	{
		try
		{
			fw=new FileWriter("CustDetails.TXT",true);
			br=new BufferedReader(new InputStreamReader(System.in));
		
			System.out.println("enter first name");
			String fn=br.readLine();
			System.out.println("enter surname");
			String ln=br.readLine();
			System.out.println("password");
			String pw=br.readLine();
			System.out.println("MobileNo");
			String mn=br.readLine();
			System.out.println("Age");
			String a=br.readLine();
			System.out.println("Minimum Balance Amount");
			String MBA=br.readLine();
			
			
			
			fw.write(fn);
			fw.write("#");
			fw.write(ln);
			fw.write("#");
			fw.write(pw);
			fw.write("#");
			fw.write(mn);
			fw.write("#");
			fw.write(a);
			fw.write("#");
			fw.write(MBA);
			fw.write("#");
			fw.write("\n");
			
			
			//fw.write(id);
			int id=Integer.parseInt(r1.getid());
			++id;
			fw.write(String.valueOf(id));
			w1.writeId(String.valueOf(id));
			System.out.println("ur id is"+id);
			
	 }catch(Exception e) {
			e.printStackTrace();
		}finally
		{
			try {
				br.close();
				fw.close();
				
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
	}

}