package multithreadingdemo;

class Demo {
	 int balance = 1000;

	 synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing...");
            balance = balance - amount;
            System.out.println("Withdraw done by " + Thread.currentThread().getName());
            System.out.println("Current balance: " + balance);
        } else {
            System.out.println("Insufficient balance for " + Thread.currentThread().getName());
        }
    }
}

public class SynchronizationDemo {
    public static void main(String[] args) {
        Demo acc = new Demo();

        Thread t1 = new Thread(() -> acc.withdraw(500), "Thread-1");
        Thread t2 = new Thread(() -> acc.withdraw(700), "Thread-2");

        t1.start();
        t2.start();
    }
}
//ya program madhe ky hoil ki synchronization use nahi kese tr t1,t2 he doni yekdmch rupess kadayla yatil pan te possible nahi
//synchronization use kese tr t1 chi process complete hoil nanatar ch t2 kam karel 
//manun multithreading madhe synchronization use karata karn ,one-or more thead yek sath yenar nahit

/*class BankBalance {
	int balance =1000;
	
	synchronized void withdraw(int amount)
	{
		balance=balance-amount;
		System.out.println("withdraw done by" + Thread.currentThread().getName());
		System.out.println("current balance:"+balance);
	}
}
public class SynchronizationDemo
{
	public static void main(String args[])
	{
		BankBalance acc=new BankBalance();
		Thread t1=new Thread(() ->acc.withdraw(500),"t1");
		Thread t2=new Thread(() ->acc.withdraw(700),"t2");
		
		t1.start();
		t2.start();
	}
}*/










