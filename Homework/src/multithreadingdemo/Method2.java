package multithreadingdemo;

public class Method2 implements Runnable
{
   public void run()
   {
	   System.out.println("thread task");
   }
   
   
  /* public void run1()
   {
	   System.out.println("second");
   }
   public void start()
   {
	   System.out.println("noo");
   }*/
   
   
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method2 t=new Method2();// method class madhe start method nahi manun thread cha obj create kelas
		Thread th = new Thread(t);
		th.start();

	}

}
