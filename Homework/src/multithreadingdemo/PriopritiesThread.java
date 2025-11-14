package multithreadingdemo;

/*public class PriopritiesThread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       System.out.println(Thread.currentThread().getPriority());
	}

}
*/

public class PriopritiesThread extends Thread
{
	public void run()
	{
		System.out.println("child thread");
		System.out.println("child thread priority"+Thread.currentThread().getPriority());
	}
	public static void main(String args[])
	{
		System.out.println("main thread old prioprty:"+Thread.currentThread().getPriority());
		
		//Thread chi prioprity set karaychi aasel tr 
		
		Thread.currentThread().setPriority(10);
		System.out.println("main thead new prioprity:"+Thread.currentThread().getPriority());
		PriopritiesThread t=new PriopritiesThread();
		//t.setPriority(3);   ya thikani pan priority set karu shakto
		t.start();
		
		
	}
}

