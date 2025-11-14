package multithreadingdemo;

public class ThreadNameDemo
{
       
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        System.out.println("hello");
        System.out.println(Thread.currentThread().getName());
        
        
        Thread.currentThread().setName("sneha");
        System.out.println("New TheasName :  "+Thread.currentThread().getName());
	}

}
