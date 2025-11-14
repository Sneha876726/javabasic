
public class CollegeMIS {   //
//properties 
	int stdID;
	String stdName;
	//constructor
	public CollegeMIS() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CollegeMIS(int stdID, String stdName) {
		super();
		this.stdID = stdID;
		this.stdName = stdName;
	}
	void disp() {
    System.out.println("student data is" +stdID+"\t" +stdName);
}
}
//child class
class Stud_Subj extends CollegeMIS{ // now the compiler understands that CollegeMIS is the parent
	String[] subj;

public Stud_Subj(int stdID,String stdName,String[] subj) {
	super(stdID,stdName);//INVOKING THE SUPER  CLASS CONSTRUCTOR
	this.subj = subj;
}
	// method overriding
void disp() {
	super.disp();
	// displaying the subject's name
	for(int i=0;i<subj.length;i++)
		System.out.println(subj[i]);
}
}
