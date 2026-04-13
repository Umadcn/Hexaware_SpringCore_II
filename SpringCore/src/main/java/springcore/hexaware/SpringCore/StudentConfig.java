package springcore.hexaware.SpringCore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {
	
	@Bean(name="st1")
	public Student1 getStudent() {
		Student1 s =new Student1();
		s.setRollno(101);
		s.setName("Ajay");
		s.setMarks(90.95);
		return s;
	}
	
	@Bean(name="clg1")
	public College getCollege() {
		College c = new College();
		c.setCid(001);
		c.setCname("Panimalar Engineering College");
		c.setS1(getStudent());
		return c;
	}
	
}
