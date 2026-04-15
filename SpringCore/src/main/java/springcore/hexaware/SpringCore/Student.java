package springcore.hexaware.SpringCore;

import java.util.Map;

public class Student {
	
	private int sid;
	private String sname;
	private Department sdept;
	private Map<String, Integer> marks;

    // Setter is required for property injection
    public void setMarks(Map<String, Integer> marks) {
        this.marks = marks;
    }
	
	public Student() {}
	
	public Student(int sid, String sname, Department sdept) {
	    this.sid = sid;
	    this.sname = sname;
	    this.sdept = sdept;
	}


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
		return "Student [sid=" + sid + ", sname=" + sname + ", sdept=" + sdept + ", marks=" + marks + "]";
	}


	
	
	
	
}
