package multithreadingdemo;

/*public class SleepMethod {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++)
		{
			Thread.sleep(1000);
			System.out.println(i);
		}

	}

}*/

//both program ch output same cha rahnar pan fkt method vegali rahnar

public class SleepMethod extends Thread
{
	public void run()
	{
		for(int i=1;i<=5;i++)
		{
			try
			{
				Thread.sleep(1000);
				//Thread.sleep(-1);
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
			System.out.println(i);
		}
	}
  public static void main(String[] args) {
	  {
		  SleepMethod t1=new SleepMethod();
		  t1.start();
	  }
}
}


