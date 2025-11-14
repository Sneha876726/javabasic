package multithreadingdemo;

public class ThreadNameDemo2 extends Thread
{
	public void run()
	{
		System.out.println("thread task"+Thread.currentThread().getName());
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("hello "+Thread.currentThread().getName());
		
		ThreadNameDemo2 t1=new ThreadNameDemo2();
		t1.start();

	}

}
