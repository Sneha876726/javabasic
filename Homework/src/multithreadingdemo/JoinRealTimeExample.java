 package multithreadingdemo;
//real time example for food delivery 
class OrderThread extends Thread {
    public void run() 
    {
        System.out.println("Order placed successfully!");
        try 
        { 
        	Thread.sleep(1000); 
        	} 
        catch (InterruptedException e)
        {
        	System.out.println(e); 
        	}
    }
}

class PaymentThread extends Thread {
    public void run() {
        System.out.println("Payment completed successfully!");
        try
        { 
        	Thread.sleep(1000); 
        	} 
        catch (InterruptedException e)
        { 
        	System.out.println(e);
        	}
    }
}

class DeliveryThread extends Thread {
    public void run() {
        System.out.println("Order delivered successfully!");
    }
}

public class JoinRealTimeExample 
{
    public static void main(String[] args)
    {
        OrderThread order = new OrderThread();
        PaymentThread payment = new PaymentThread();
        DeliveryThread delivery = new DeliveryThread();

        try {
            order.start();
            order.join();    // Wait for order to complete

            payment.start();
            payment.join();  // Wait for payment to complete

            delivery.start(); // Start delivery finally
        } 
        catch (InterruptedException e)
        {
            System.out.println(e);
        }
    }
}
