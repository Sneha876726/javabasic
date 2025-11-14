
public class DemoStudentName {
 
	public static void main(String args[]) {
		//TODO auto generate method stub
		// create an object and inject values
		StudentDataCapture sd = new StudentDataCapture(1,"sneha",99,89);
		//
		ProcessStudentData psd = new ProcessStudentData();
		// get the total msk
		System.out.println(" tot msk is "+tot_msk);
		//other way
		int tot_mks = psd.gettotMks(sd);
		System.out.println("tot mks is"+ tot_mks);
		/*
		 if you want to get the avg
		 sysout("................+psd.getTotMks(sd)/2
		 */
	}
}
