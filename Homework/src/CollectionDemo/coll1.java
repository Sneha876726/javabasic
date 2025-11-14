package CollectionDemo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
public class coll1{

	public static void main(String args[])
	{
		ArrayList al= new ArrayList();
		al.add(10);
		al.add("sneha");
		al.add(true);
		
		HashSet hs= new HashSet();
		hs.add(10);
		hs.add("soham");
		
		//List l1= new ArrayList(); correct aahe
		//List l2 = new ArrayList();
		
		HashMap hm=new HashMap();
		hm.put(101, "sneha");
		hm.put(234, "vishnu");
	//	set l3 = new HashSet();    chukiche aahe 
		
		
		//  Output print karne ke liye
        System.out.println("ArrayList: " + al);
        System.out.println("HashSet: " + hs);
        System.out.println("HashMap: "+ hm);
    
	}
}
