package CollectionDemo;

import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet ts= new TreeSet();
		// follows the sorting order
		ts.add(10);
		ts.add(50);
		ts.add(30);
		ts.add(90);
		ts.add(10);// duplicate value does not dstore 
		//ts.add("sneha");
		//ts.add("soham");
		//ts.add("savita");
		//ts.add("balaji");
				 
		//ts.add(10.4);
		
// does not allow the null exception in the tree set
		//ts.add(null);
		//ts.add(null);
		
		System.out.println(ts);

	}

}
