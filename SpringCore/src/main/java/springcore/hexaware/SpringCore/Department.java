package springcore.hexaware.SpringCore;

public class Department {
	
	int deptid;
	String demptname;
	Employee empobj;
	
	Department()
	{
	
	}
	
	

	public Department(int deptid, String demptname, Employee empobj) {
		this.deptid = deptid;
		this.demptname = demptname;
		this.empobj = empobj;
	}

	public void setEmpobj(Employee empobj) {
		this.empobj = empobj;
	}



	public int getDeptid() {
		return deptid;
	}
	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}
	public String getDemptname() {
		return demptname;
	}
	public void setDemptname(String demptname) {
		this.demptname = demptname;
	}



	@Override
	public String toString() {
		return "Department [deptid=" + deptid + ", demptname=" + demptname + ", empobj=" + empobj + "]";
	}



	public Employee getEmpobj() {
		return empobj;
	}

	
 
}