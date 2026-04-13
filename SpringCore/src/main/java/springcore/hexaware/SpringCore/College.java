package springcore.hexaware.SpringCore;

import org.springframework.beans.factory.annotation.Autowired;

public class College {
	int cid;
	String cname;
	@Autowired
	Student1 s1;
	
	public College() {}
	
	
	
	public College(int cid, String cname, Student1 s1) {
		this.cid = cid;
		this.cname = cname;
		this.s1 = s1;
	}



	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public Student1 getS1() {
		return s1;
	}
	public void setS1(Student1 s1) {
		this.s1 = s1;
	}



	@Override
	public String toString() {
		return "College [cid=" + cid + ", cname=" + cname + ", s1=" + s1 + "]";
	}
	
	
	
}
