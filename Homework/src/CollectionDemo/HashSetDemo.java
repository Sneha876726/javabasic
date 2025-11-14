package CollectionDemo;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet hs = new HashSet();
		hs.add(10);
		hs.add(10);
		hs.add(20);
		hs.add(30);
		hs.add(40);
		hs.add(null);
		hs.add(null);
		hs.add("sneha");
		hs.add("sneha");
		hs.add("soham");
		
		System.out.println(hs);
		Iterator itr=hs.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.hasNext());
		}
;
	}

}
