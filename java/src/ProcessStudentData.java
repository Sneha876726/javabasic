
public class ProcessStudentData {

	public ProcessStudentData() {
		super();
		// TODO Auto-generated constructor stub
	}
 //method to get the total msk
	int genTOMKs(StudentDataCapture sd) {
		/* int  tot_msk=sd.msk_cse+ sd.mks_mm;
		 return tot_mks;*/
		 
		return(sd.mks_cse + sd.mks_mm);
	}
	}
