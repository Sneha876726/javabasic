package CollectionDemo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap hm= new HashMap();
		hm.put(101,"sneha");
		hm.put(102, "soham");
		hm.put(105,"savita");
		hm.put(104,"roham");
		hm.put(100, "null");
		hm.put(null, "null");
		 System.out.println(hm);
		
		Set set=hm.entrySet();//entry {}
		System.out.println(set);// set []
		
		Iterator itr=set.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
			

	}
}
