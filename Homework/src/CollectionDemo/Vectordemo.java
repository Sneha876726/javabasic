package CollectionDemo;

import java.util.Vector;

public class Vectordemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector v =new Vector();
		v.add(10);
		v.add("sneha");
		v.add(20);
		v.add(10);
		v.add("vishnu");
		v.add("vishnu");
		v.add(null);
		v.add(null);
		v.capacity();
		System.out.println(v);
		System.out.println(v.lastElement());
		System.out.println(v.firstElement());
		System.out.println(v.capacity());

	}

}
