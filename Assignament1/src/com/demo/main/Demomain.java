/*package com.demo.main;

import com.demoelectric.DemosticInterface;

public class Demomain {
	public static void main(String args[]) {
		//todo
		//create
		DemosticInterface  cust;
		
		//using DMD
		cust = new Demosticimpt();
		//get
		int bill= cust.calcBill(170);
		System.out.println( " total bill" +bill););
	}

}*/

package com.demo.main;

import com.demoelectric.DemosticInterface;
import com.demoelectric.Demosticimpt.DomesticImpl;

public class DemoMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//create an object for the impl class
		DemosticInterface cust;
		
		//using DMD(dynamic method dispatch)
		cust=new DemosticInterface()(111,"java");
		
		//get the bill for the customer
		int bill=cust.calcBill(30);
		System.out.println("total bill to be paid "+bill);
		

	}

}

