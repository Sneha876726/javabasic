import java.util.Scanner;
class factorial2 {
 public static void main(String args[]) {
	 Scanner s =new Scanner(System.in);
	 System.out.println(" enter number");
			 int no = s.nextInt();
	         int fact=1;
	     for( int i=no; i>=1; i--){//for(int i =1;i<=no;i++)
	    	 
	    	 fact=fact*i;
	      }
	     System.out.println(fact);
	  }
 }















