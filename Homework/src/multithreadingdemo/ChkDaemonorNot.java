package multithreadingdemo;

/*public class ChkDaemonorNot  extends Thread
{
    public void run()
    {
    	System.out.println(Thread.currentThread().isDaemon());
    	System.out.println("Daemon thread");
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main thread");
		ChkDaemonorNot t=new ChkDaemonorNot();
		t.setDaemon(true);
		t.start();
		
	}

}*/


// same program only if- else condition 

public class ChkDaemonorNot  extends Thread
{
    public void run()
    {
    	if(Thread.currentThread().isDaemon())
    	{
    		System.out.println("daemon thread");
    	}
    	else
    	{
    		System.out.println("child thread");
    	}
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main thread");//yala comment kele tr output kahi nahi yenar 
		ChkDaemonorNot t=new ChkDaemonorNot();
		t.setDaemon(true);
		t.start();
		
	}

}