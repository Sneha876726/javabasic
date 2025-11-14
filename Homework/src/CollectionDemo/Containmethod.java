package CollectionDemo;

import java.util.ArrayList;

public class Containmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList al=new ArrayList();
		al.add(100);
		al.add(200);
		
		System.out.println(al);
		
		System.out.println(al.contains(100));// al.add me hai 100 to true print karega //contain
		System.out.println(al.contains(500));//500 ye method me nahi hai to false print karega 
		System.out.println(al.isEmpty());// add madhe value aahet manun false return karel //isEmpty
		System.out.println(al.size());
	}

}
