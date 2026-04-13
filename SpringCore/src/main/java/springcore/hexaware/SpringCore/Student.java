package springcore.hexaware.SpringCore;

public class Student {
	
	private int sid;
	private String sname;
	private Department sdept;
	
	public Student() {}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public Department getSdept() {
		return sdept;
	}

	public void setSdept(Department sdept) {
		this.sdept = sdept;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sdept=" + sdept + "]";
	}
	
	
	
	
}
