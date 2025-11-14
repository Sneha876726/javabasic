package multithreadingdemo;

public class yieldMethodExample extends Thread
{
	public void run()
	{
	
  for(int i=1;i<=5;i++)
  {
	  System.out.println(Thread.currentThread().getName()+ "is working--step"+i);
  } 
	  Thread.yield();
	  
  }
 public static void main(String args[])
 {
	 yieldMethodExample t1=new yieldMethodExample();
	 yieldMethodExample t2=new yieldMethodExample();
	 
	 t1.setName("Employee-A");
	 t2.setName("Employee-B");
	 
	  t1.start();
	  t2.start();
 }
 }
 
  
