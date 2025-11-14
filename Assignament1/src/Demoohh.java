public class Demoohh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
// creating the child class object
		String subj[] ={"maths","phy","chem"};
		Stud_Subj child = new Stud_Subj(1,"java",subj);
		//child.
		child.disp();// drawback, as JVM is confused which method it has to invoke ( super / child)
	}

}