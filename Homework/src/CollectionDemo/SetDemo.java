package CollectionDemo;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetDemo {
	public static void main(String args[]) {
		Set s=new HashSet();
		s.add(100);
		s.add(400); 
		s.add(200);
		s.add(300);
		//s.add(300);//duplicate element not allow 
		//s.add(300);
		//null value oly one time allowed
		s.add(null);
		s.add(null);
		System.out.println(s);
		Iterator itr=s.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		
		
			}
		
	}
		
	}


