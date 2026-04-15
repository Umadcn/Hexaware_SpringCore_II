package springcore.hexaware.SpringCore;

import java.util.ArrayList;
import java.util.List;

public class Employee {
	private int empid;
	private String empname;
	private double salary;
    private List<String> projects = new ArrayList<>();

	
	public List<String> getProjects() {
		return projects;
	}



	public void setProjects(List<String> projects) {
		this.projects = projects;
	}



	public Employee() {}
	


	public Employee(int empid, String empname, double salary, List<String> projects) {
		this.empid = empid;
		this.empname = empname;
		this.salary = salary;
		this.projects = projects;
	}



	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}



	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + ", salary=" + salary + ", projects=" + projects
				+ "]";
	}

	
	
	
	
}
