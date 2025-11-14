package multithreadingdemo;

public class yieldMethos extends Thread
{
	public void run()
	{
		Thread.yield();
		
		for( int i =1;i<=5;i++)
		{
			System.out.println(Thread.currentThread().getName()+"-"+i);
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		yieldMethos t=new yieldMethos();
		t.start();
		
		//Thread.yield();ya thikani yield methiod lihil tr main method stop hoto aani baki thread la chance milato
		
		for(int i=1; i<=5;i++)
		{
			System.out.println(Thread.currentThread().getName()+" - "+i);
		}
	}

}
