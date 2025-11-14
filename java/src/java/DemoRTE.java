/*package java;

public class DemoRTE {
	
	public static void main(String args[]) {
		try {
		int len=args.length;
		
		System.out.println("");
		System.out.println("division done");
		}
		catch(ArithmeticException ae)
		System.out.println("how can divide a no by 0");
		ae.printStackTrace();
	
	
		try {
		int[] a= {10,20,30};
				
		System.out.println(a[4]);
		System.out.println(args[2]);
		System.out.println("all good");
		}
		catch(ArrayIndexOutOfBoundsException aiobe) {
			aiobe.printStackTrace();
		}
		try {
		A obj =null;
		obj.disp();
		}
		catch(NullPointerException npe) {
			npe.printStackTrace();
		}
		finally {
		
System.out.println("finally, at the end of the program");
	

}
class A{
	void disp() {
		System.out.println("inside class a");}
}*/
//package mypackage;  // optional, avoid using "java" as package name

class A {
    void disp() {
        System.out.println("Inside disp() method of class A");
    }
}

public class DemoRTE {

    public static void main(String args[]) {
        
        // Arithmetic Exception
        try {
            int x = 10 / 0;  // will throw ArithmeticException
            System.out.println("division done");
        }
        catch (ArithmeticException ae) {
            System.out.println("How can you divide a number by 0?");
            ae.printStackTrace();
        }

        // Array Index Out of Bounds Exception
        try {
            int[] a = {10, 20, 30};
            System.out.println(a[4]);   // throws ArrayIndexOutOfBounds
            System.out.println(args[2]); 
            System.out.println("all good");
        }
        catch (ArrayIndexOutOfBoundsException aiobe) {
            aiobe.printStackTrace();
        }

        // Null Pointer Exception
        try {
            A obj = null;  // null object
            obj.disp();    // throws NullPointerException
        }
        catch (NullPointerException npe) {
            npe.printStackTrace();
        }

        // Finally block
        finally {
            System.out.println("finally, at the end of the program");
        }
    }
}

