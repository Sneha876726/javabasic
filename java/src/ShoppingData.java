//comment
public class ShoppingData {
//properties
	int custId;
	String custName;
	int bill_no;
	public ShoppingData() {
		//super();
		// TODO Auto-generated constructor stub
	}
	public ShoppingData(int custId, String custName, int bill_no) {//parametrixed constructor,overloaded constructor
		super();
		this.custId = custId;
		this.custName = custName;
		this.bill_no = bill_no;
	}
	
	
//constructor - default/overloaded
	
//method
	void showCustData() {
		System.out.println("cust data is " +custId +"\t" + custName+"\t" +"bill_no");
	}
}
