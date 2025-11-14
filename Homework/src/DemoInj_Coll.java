/*import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class DemoInj_Coll {

    public static void main(String[] args) {
        FileReader fr = null;
        BufferedReader br = null;
        FileWriter fw = null;

        ArrayList<EmployeeData> al = new ArrayList<>();
        StringTokenizer st;
        String data;

        try {
            // Reading employee data from file
            fr = new FileReader("emp.txt");
            br = new BufferedReader(fr);

            data = br.readLine();
            while (data != null) {
                st = new StringTokenizer(data, "#");
                while (st.hasMoreElements()) {
                    int emp_id = Integer.parseInt(st.nextToken());
                    String emp_name = st.nextToken();
                    int emp_bsal = Integer.parseInt(st.nextToken());

                    // Inject into object and add to collection
                    al.add(new EmployeeData(emp_id, emp_name, emp_bsal));
                }
                data = br.readLine();
            }

            // Writing processed employee data into new file
            fw = new FileWriter("emp_output.txt");

            for (EmployeeData ed : al) {
                String id = String.valueOf(ed.getEmpId());
                String name = ed.getEmpName();
                String bsal = String.valueOf(ed.getBsal());
                String pf = String.valueOf(ed.getPF());
                String hra = String.valueOf(ed.getHRA());

                // Writing formatted data
                fw.write(id + "#" + name + "#" + bsal + "#" + pf + "#" + hra);
                fw.write("\n");
            }

            // Printing collection to console
            System.out.println("Employee Details: ");
            for (EmployeeData ed : al) {
                System.out.println(ed);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null) br.close();
                if (fr != null) fr.close();
                if (fw != null) fw.close();
                System.out.println("Resources closed successfully (inside finally).");
            } catch (Exception e) {
                System.out.println("Error while closing resources: " + e);
            }
        }
    }
}

// EmployeeData Class
class EmployeeData {
    int empId;
    String empName;
    int bsal;

    public EmployeeData() {
        super();
    }

    public EmployeeData(int empId, String empName, int bsal) {
        super();
        this.empId = empId;
        this.empName = empName;
        this.bsal = bsal;
    }

    // PF calculation (12% of basic)
    int getPF() {
        return (int) (0.12f * bsal);
    }

    // HRA calculation (20% of basic)
    int getHRA() {
        return (int) (0.20f * bsal);
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public int getBsal() {
        return bsal;
    }

    // Overriding toString() for easy printing
    @Override
    public String toString() {
        return "Employee [ID=" + empId + ", Name=" + empName + ", Basic=" + bsal +
               ", PF=" + getPF() + ", HRA=" + getHRA() + "]";
    }
}*/
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class DemoInj_Coll {

    public static void main(String[] args) {
        FileReader fr = null;
        BufferedReader br = null;
        FileWriter fw = null;

        ArrayList<EmployeeData> al = new ArrayList<>();
        StringTokenizer st;
        String data;

        try {
            fr = new FileReader("emp.txt");
            br = new BufferedReader(fr);

            data = br.readLine();
            while (data != null) {
                st = new StringTokenizer(data, "#");
                while (st.hasMoreElements()) {
                    int emp_id = Integer.parseInt(st.nextToken());
                    String emp_name = st.nextToken();
                    int emp_bsal = Integer.parseInt(st.nextToken());

                    // injection
                    al.add(new EmployeeData(emp_id, emp_name, emp_bsal));
                }
                data = br.readLine();
            }

            // Write processed data into output file
            fw = new FileWriter("emp_output.txt");

            for (EmployeeData ed : al) {
                String id = String.valueOf(ed.getEmpId());
                String name = ed.getEmpName();
                String bsal = String.valueOf(ed.getBsal());
                String pf = String.valueOf(ed.getPF());
                String hra = String.valueOf(ed.getHRA());

                // write data into the file
                fw.write(id + "#" + name + "#" + bsal + "#" + pf + "#" + hra);
                fw.write("\n");
            }

            // Print collection
            System.out.println("Employee Details:");
            for (EmployeeData ed : al) {
                System.out.println(ed);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null) br.close();
                if (fr != null) fr.close();
                if (fw != null) fw.close();
                System.out.println("All resources closed successfully!");
            } catch (Exception e) {
                System.out.println("Error closing resources: " + e);
            }
        }
    }
}

// EmployeeData Class
class EmployeeData {
    int empId;
    String empName;
    int bsal;

    public EmployeeData() {
        super();
    }

    public EmployeeData(int empId, String empName, int bsal) {
        super();
        this.empId = empId;
        this.empName = empName;
        this.bsal = bsal;
    }

    // PF calculation (12%)
    int getPF() {
        return (int) (0.12f * bsal);
    }

    // HRA calculation (20%)
    int getHRA() {
        return (int) (0.20f * bsal);
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public int getBsal() {
        return bsal;
    }

    @Override
    public String toString() {
        return "Employee [ID=" + empId + ", Name=" + empName + ", Basic=" + bsal +
                ", PF=" + getPF() + ", HRA=" + getHRA() + "]";
    }
}

