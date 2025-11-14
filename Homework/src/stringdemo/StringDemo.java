package stringdemo;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s2=new String();
		System.out.println(s2.length());
		
		String s3=new String("sneha");
		System.out.println(s3.length());
		

		StringBuffer sb=new StringBuffer("sneha");
		String s4=new String(sb);
		System.out.println(s4);
		
		StringBuilder sm=new StringBuilder("sneha");
		String s5=new String(sm);
		System.out.println(s5);
		

	}

}
