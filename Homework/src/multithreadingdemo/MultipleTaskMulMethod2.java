package multithreadingdemo;


class MusicThred extends Thread{
    public void run()
    {
	    System.out.println("playing music.....");
    }
}

class VideoThread extends Thread{
	public void run()
	{
	System.out.println("playing video.....");	
	}
}

class TimerThread extends Thread{
	public void run()
	{
	System.out.println("Timerexecuting.....");	
	}
}
public class MultipleTaskMulMethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MusicThred t1=new MusicThred();
		    t1.start();
	    VideoThread t2=new VideoThread();
	        t2.start();
	     TimerThread t3=new TimerThread();
	        t3.start();
		      
	}

}
