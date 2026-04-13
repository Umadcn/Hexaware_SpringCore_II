package springcore.hexaware.SpringCore;
import org.springframework.context.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	
    	AnnotationConfigApplicationContext annot = new AnnotationConfigApplicationContext(StudentConfig.class);
    	
    	Student1 s1 = (Student1)annot.getBean("st1");
    	
    	System.out.println(s1.toString());
    	
    	
    	College c1 = (College)annot.getBean("clg1");
    	
    	System.out.println(c1.toString());
    	
    	
    	System.out.println();
    	
    	  System.out.println("Student Name: " + c1.getS1().getName());
          System.out.println("Marks: " + c1.getS1().getMarks());   	
    	
    	
    	
    	
    	
    	
    	
    	
    	
//    	ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
////    	Employee e1 = (Employee)context.getBean("emp1");
////    	Employee e2 = (Employee)context.getBean("emp2");
////        System.out.println(e1.toString() );
////        System.out.println(e2.toString() );
//
////Department detp1 =(Department)context.getBean("dept1");
////    	
//Department detp1 =(Department)context.getBean("dept1");
//    	
//        System.out.println( detp1.toString() );
// 
//        Employee e1=detp1.getEmpobj();
//        System.out.println( e1.toString() );
// 
//        System.out.println( detp1.toString() );
//        
//        Student stud = (Student)context.getBean("stud1");
//        System.out.println(stud.toString());
    }
}
