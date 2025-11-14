package com.collection;

import java.util.Map;
import java.util.HashMap;

public class DemoCart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//defining the map -adding items to the mao 
		Map<Integer,ItemDescription> itemDesc = new HashMap<>();
		itemDesc.put(1, new ItemDescription("apple",35.0f));
		itemDesc.put(2, new ItemDescription("orange",25.0f));
		
		//adding iteam to the cart
		Map<Integer,Integer> cart = new HashMap<>();
		cart.put(1, 10);
		cart.put(2, 20);
		
		//check out
		ChkOut chk_out = new ChkOut();
		System.out.println("tot amt to be paid "+chk_out.pay(itemDesc,cart));

	}

}
class ChkOut{
	int pay(Map<Integer,ItemDescription> item_desc,Map<Integer,Integer> cart) {
		int tot_cost =0;
		//getting all thr entity from the cart
		//iteratting every cart object to get the unit cost and multiple qty
		for(Map.Entry<Integer, Integer>crt: cart.entrySet()) {
			//
			ItemDescription item=item_desc.get(crt.getKey());
			//
			tot_cost +=item.unit_cost * crt.getValue();
		}
		return tot_cost;
	}
}
class ItemDescription{
	String item_name;
	float unit_cost;
	public ItemDescription() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ItemDescription(String item_name, float unit_cost) {
		super();
		this.item_name = item_name;
		this.unit_cost = unit_cost;
	}
	@Override
	public String toString() {
		return "ItemDescription [item_name=" + item_name + ", unit_cost=" + unit_cost + "]";
	}
	
}
