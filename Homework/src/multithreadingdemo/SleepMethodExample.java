package multithreadingdemo;
 
 public class SleepMethodExample {
	    public static void main(String[] args) {
	        System.out.println("Welcome to SBI ATM!");

	        try {
	            System.out.println("Connecting to Bank Server...");
	            Thread.sleep(2000); // 2 seconds delay

	            System.out.println("Verifying your PIN...");
	            Thread.sleep(1500); // 1.5 seconds delay

	            System.out.println("Processing Transaction...");
	            Thread.sleep(3000); // 3 seconds delay

	            System.out.println("Transaction Successful! Please collect your cash.");

	        } catch (InterruptedException e) {
	            System.out.println("Transaction Interrupted!");
	        }

	        System.out.println("Thank you for using SBI ATM!");
	    }
	}
