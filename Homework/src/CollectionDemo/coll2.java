package CollectionDemo;

import java.util.ArrayList;

public class coll2 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
           ArrayList al =new ArrayList();
           al.add(100);
           al.add(200);
           al.add(300);
           
          System.out.println(al);
          
          ArrayList al2=new ArrayList();
          al2.add("aaa");
          al2.add("bbb");
          al2.add("ccc");
          System.out.println(al2);
          
       //al2 element add in the al 
          
          al.addAll(al2);
          System.out.println(al);
          
        /*  al2.addAll(al);
          System.out.println(al2);
          
          al2.addAll(al);
          System.out.println(al);
          
          al.addAll(al);
          System.out.println(al);
          
          
          
          al2.addAll(al2);
          System.out.println(al2);*/
          
            
	}

}
