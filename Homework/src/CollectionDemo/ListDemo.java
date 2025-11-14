package CollectionDemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListDemo{
	public static void main(String args[]) {
		List l=new ArrayList();
		l.add(0,100);
		l.add(1,200);
		
		l.add(100);//duplicate elements add kar sakte hai
		l.add(100);
		
		//null value allow and print many time  
		l.add(null);
		l.add(null);
		System.out.println(l);
		Iterator itr=l.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}	
		
	}
}
