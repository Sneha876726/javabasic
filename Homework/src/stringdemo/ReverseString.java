package stringdemo;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello";
		
		char[] chArr=s.toCharArray();
		for(int i=chArr.length-1;i>=0;i--)
		{
			System.out.println(chArr[i]);
		}
		System.out.println(" ");
//second approch
		
		for(int i=s.length()-1;i>=0;i--)
		{
			System.out.println(s.charAt(i));
		}
	}

}


