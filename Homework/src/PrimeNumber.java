
/*public class PrimeNumber {
	public static void main(String args[]) {
		
		int no=8;
		int temp=0;
		for(int i=2;i<=no-1;i++) {
			
			if(no%i==0)
			{
				temp=temp+1;
			
			}
		}
		
		if(temp==0) {
		System.out.println(no+"is prime no");
		}
		else {
			System.out.println(no+"is not prime");
		}
	}

}*/
import java.util.Scanner;
public class PrimeNumber {
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
				System.out.println("enter the no");
		int no=s.nextInt();
		//int no=8;
		int temp=0;
		for(int i=2;i<=no-1;i++) {
			
			if(no%i==0)
			{
				temp=temp+1;
			
			}
		}
		
		if(temp==0) {
		System.out.println(no+"is prime no");
		}
		else {
			System.out.println(no+"is not prime");
		}
	}

}
