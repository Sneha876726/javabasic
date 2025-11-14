package CollectionDemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map map=new HashMap();
		map.put(101, "sneha");
		map.put(102, "soham");
		map.put(103, "savita");
		map.put(104, "balaji");
		map.put(105, "vishnu");
		map.put(106, "sneha");
		map.put(104, "shweta");
		map.put(null, null);
		map.put(null, "xys");
		
		System.out.println(map);
		System.out.println(map.containsKey(103));
		System.out.println(map.get(102));
		
		
		/*ArrayList al=new ArrayList();
		al.add(101);
		al.add("sneha");
		al.add("203");
		al.add("sneha");
		al.add(20.6);
		System.out.println(al);*/
		
	}

}
