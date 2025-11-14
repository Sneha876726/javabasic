package multithreadingdemo;

public class Method extends Thread
{
      public void run()
      {
	System.out.println("thread task");
}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method t=new Method();
		t.start();             //t.run kele tar simple method hoil  thread nahi
	                          //	t.run();double output
	                          //	t.start();exception 

	}
}
	