
public class DemoCustMain {

	public static void main(String[] args) {
		
		ShoppingData cust1;
		
	    cust1=new ShoppingData();
	    
	    cust1.showCustData();
		
	    
	    cust1.custId=111;
	    cust1.custName="java";
	    cust1.bill_no=1234;
	    // using overloaded
	    // object creation and injuction of value into the object in 1 shot
	    
	    cust1.showCustData();
	    ShoppingData cust2 = new ShoppingData(222,"spring",999);
		//invoking the method
	    cust2.showCustData();
		 

	}

}
