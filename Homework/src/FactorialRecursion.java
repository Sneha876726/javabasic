import java.util.Scanner;
public class FactorialRecursion {
	static int fact=1;
	public static void main(String args[]) {
		Scanner s=new Scanner(System.in);
				System.out.println(" enter number");
				int no=s.nextInt();
				 FactorialRecursion ob=new FactorialRecursion();
				 ob.calcfact(no);
				 System.out.println("factorial"+no+"is"+fact);
	}
	void calcfact(int no)// new method to be create  by compiler  and in 
	{
		if(no>=1) {
			fact=fact*no;
			calcfact(no-1);
			
		}
		
		
	}

}
