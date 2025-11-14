package multithreadingdemo;

public class joinMethod extends Thread
{
   public void run()
   {
	   for(int i=1;i<=3;i++)
	   {
		   System.out.println(Thread.currentThread().getName()+" runnimg "+i);
	   
	   try
	   {
		   Thread.sleep(500);
	   }
	   catch(InterruptedException e)
	   {
		   System.out.println(e);
	   }
   }
   }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		joinMethod t1=new joinMethod ();
		joinMethod  t2=new joinMethod();
		joinMethod  t3=new joinMethod ();
		
		t1.start();
		try
		{
			t1.join();
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
		
		
		
		t2.start();
		try
		{
			t2.join();
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
		//t3.start();
	}

}
