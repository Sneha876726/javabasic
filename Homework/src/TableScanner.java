import java.util.Scanner;
public class TableScanner {
	
	public static void main (String args[])
	{
		Scanner S= new Scanner(System.in);
		
		System.out.println(" enter the number you want to print");
		
		int x =S.nextInt();
		for(int i=1;i<=10;i++) {
		System.out.println(x+"*"+i+"="+x*i);
			
		}
	}

}
