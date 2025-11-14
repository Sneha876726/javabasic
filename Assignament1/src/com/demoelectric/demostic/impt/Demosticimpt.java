package com.demoelectric.demostic.impt;

import com.demoelectric.DemosticInterface;

public class Demosticimpt implements DemosticInterface {


	//this is extra for taking properties and making constructor there was no need off this block
	int custId;
	String custName;
	

	public Demosticimpt() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Demosticimpt(int custId, String custName) {
		super();
		this.custId = custId;
		this.custName = custName;
	}
	
   //from here code start,here we write the incomplete block
	@Override
	public int calcBill(int noUnits) {
		//it is temp variable	
		int totCost=0;
		// TODO Auto-generated method stub
		
		if(noUnits >=0 && noUnits<=50) {
			totCost+=calc_0_50(noUnits);
		}
		
		else if(noUnits >=51 && noUnits<=100) {
			totCost+=calc_51_100(noUnits);
		}
		
		else{
			totCost+=calc_gt_100(noUnits);
		}
		return totCost;
	}
	
	 
	
	//here we difine the above declare method
	int calc_0_50(int units) {
		
		int sub=0;
		sub+=units *Z_50_UC;
		return sub;
		
	}
	
	int  calc_51_100(int units) {
      
		int sub=0;
		sub+=calc_0_50(50);
		int temp=units - 50;
		sub+=temp*F1_100_UC;
		return sub;
		
	}
	
	int calc_gt_100(int units) {
		int sub=0;
		sub+=calc_51_100(100);
		int temp=units-100;
		sub+=temp*GT_100_UC;
		return sub;
		
	}

}
