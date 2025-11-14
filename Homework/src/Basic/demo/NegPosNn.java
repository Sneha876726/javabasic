package Basic.demo;

import java.util.Scanner;

public class NegPosNn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int n=sc.nextInt();
		
		if(n>0) 
		{
			System.out.println("positive");
		}
		else if(n<0)
		{
			System.out.println("negative");
		}
		else {
			System.out.println("zero");
		}
		
      sc.close();
	}

}
