package com.collection;

import java.util.HashMap;

public class DemoMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       // Map<Integer,String> m;
		HashMap<Integer,String> hm= new HashMap<>();
		//add some obj
		hm.put(91,"India");
		hm.put(911, "USA");
		hm.put(65, "singapur");
		hm.put(91, "INDIA");
		// list out all the obj
		System.out.println(hm);
		//retrive an obj for specifi id 
		System.out.println(hm.get(91));
		System.out.println("get all the keys :"+hm.keySet());
		
		
	}

}
