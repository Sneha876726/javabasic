package Basic.demo;

import java.util.Scanner;

public class VoteExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int age=sc.nextInt();
		
	     if(age>=18) {
		System.out.println("eligblie to vote");
	     }
	     else
	     {
         System.out.println("not eligible to vote");
	     }
	     sc.close();
	}
}
