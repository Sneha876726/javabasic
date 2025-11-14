package com.exception;

public class DemoChk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ApplyForLicense al = new ApplyForLicense(111,"java");

try {
	al.applyForLicense(12);
	System.out.println("sat...");
} catch (AgeException e) {
	
	// TODO Auto-generated catch block
	e.printStackTrace();
	System.out.println("eligible tp apply after " + (16- e.getAge())+ "yrs");
}
	}

}

//writing a custom exception class
class AgeException extends Exception{
	int age;

	public AgeException(int age) {
		super();
		this.age = age;
	}

	int getAge() {
		return age;
	}
}
class ApplyForLicense{
	int per_id ;
	String name;
	public ApplyForLicense(int per_id, String name) {
		super();
		this.per_id = per_id;
		this.name = name;
	}
	// custom method to check the eligibility of the cand
	void applyForLicense(int age) throws AgeException{
		if (age <16) {
			AgeException ae=new AgeException(age);
			throw ae;
			//
			//throw new AgeException(age);
		}
		else
			System.out.println("cnad is applicable");
		}
	}
