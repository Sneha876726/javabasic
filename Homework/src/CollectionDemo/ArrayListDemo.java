package CollectionDemo;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList al2 = new ArrayList();// constructor
		al2.add(10);
		al2.add(20);
		al2.add(30);
		
		ArrayList al= new ArrayList(al2);//in this program to store the data al2 to al1
		
		System.out.println(al2);
		
		

	}

}
