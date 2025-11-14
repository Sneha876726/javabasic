package multithreadingdemo;

public class SingleTaskSingleThread extends Thread
{
	public void run()
	{
		System.out.println("thread task");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SingleTaskSingleThread t=new SingleTaskSingleThread();
           t.start();
	}

}
