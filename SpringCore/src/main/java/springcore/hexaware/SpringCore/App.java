package springcore.hexaware.SpringCore;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	
//    	ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
//    	 MobilePhone phone = (MobilePhone) context.getBean("myPhone");
//
//         System.out.println(phone.toString());
    	
    	System.out.println("--- Loading Spring Context ---");
        AbstractApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
        
        // Registers the shutdown hook to ensure @PreDestroy is called
        context.registerShutdownHook();

        System.out.println("\n--- Context is Ready ---");
        
        CloudServer server = (CloudServer) context.getBean("annotatedServer");
        System.out.println("Using annotated server : " + server.toString());
        
        System.out.println("--- Program ending, JVM shutting down ---");
    	
//System.out.println("--- Loading Java Config Context ---");
//        
//        // Notice we use AnnotationConfigApplicationContext here instead of ClassPath
//        AbstractApplicationContext context = new AnnotationConfigApplicationContext(ServerConfig.class);
//        context.registerShutdownHook(); // Tells JVM to destroy beans on exit
//
//        CloudServer server = (CloudServer) context.getBean("javaServer");
//        System.out.println("Using: " + server.toString());
    	
    	
//System.out.println("--- Starting Spring Context ---");
//        
//		AbstractApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
//        
//        context.registerShutdownHook();
//
//        System.out.println("\n--- Context is Ready ---");
//        
//        CloudServer server = (CloudServer) context.getBean("myServer");
//        
//        System.out.println(server.toString());
//        
//        System.out.println("--- Program execution is finishing, JVM will shut down soon ---\n");
    	
//    	System.out.println("--- Starting Spring Context ---");
//        // This will load the XML. Notice if any constructors fire immediately!
//        ApplicationContext context = new ClassPathXmlApplicationContext("Beans.xml");
//        System.out.println("--- Spring Context Loaded ---\n");
//
//        
//        System.out.println("=== Testing SINGLETON Scope ===");
//        // Requesting the bean multiple times
//        Item s1 = (Item) context.getBean("itemSingleton");
//        Item s2 = (Item) context.getBean("itemSingleton");
//        
//        // Check if both references point to the exact same memory address
//        System.out.println("Are s1 and s2 the exact same object? " + (s1 == s2));
//
//
//        System.out.println("\n=== Testing PROTOTYPE Scope ===");
//        // Requesting the bean multiple times
//        Item p1 = (Item) context.getBean("itemPrototype");
//        Item p2 = (Item) context.getBean("itemPrototype");
//        
//        // Check if both references point to the exact same memory address
//        System.out.println("Are p1 and p2 the exact same object? " + (p1 == p2));
//    	
//    	
//    	// Load the Spring context
//        ApplicationContext context = new AnnotationConfigApplicationContext(ItemConfig.class);
//
//        System.out.println("\n=== Testing SINGLETON Scope ===");
//        // Request the bean twice
//        Item single1 = context.getBean("singletonItem", Item.class);
//        Item single2 = context.getBean("singletonItem", Item.class);
//        
//        // Check if both references point to the exact same object in memory
//        System.out.println("Is single1 the exact same object as single2? " + (single1 == single2));
//
//
//        System.out.println("\n=== Testing PROTOTYPE Scope ===");
//        // Request the bean twice
//        Item proto1 = context.getBean("prototypeItem", Item.class);
//        Item proto2 = context.getBean("prototypeItem", Item.class);
//        
//        // Check if both references point to the same object in memory
//        System.out.println("Is proto1 the exact same object as proto2? " + (proto1 == proto2));
    	
//    	
//    	Employee e = (Employee) context.getBean("emp2");
//    	System.out.println(e.toString());


    	
//    	Employee e = (Employee)context.getBean("emp3");
//    	
//    	System.out.println(e.toString());
//    	
//    	
//    	Department d = (Department)context.getBean("dept2");
//    	
//    	System.out.println(d.toString());
//    	
//    	Student s = (Student)context.getBean("stud1");
//    	
//    	System.out.println(s.toString());
//    	
//    	
//    	Car c = (Car)context.getBean("car");
//    	
//    	c.drive();
//    	
    	
    	
    	
    	
    	
    	
    	
//    	Student1 s1 = (Student1)annot.getBean("st1");
//    	
//    	System.out.println(s1.toString());
//    	
//    	
//    	College c1 = (College)annot.getBean("clg1");
//    	
//    	System.out.println(c1.toString());
//    	
//    	
//    	System.out.println();
//    	
//    	  System.out.println("Student Name: " + c1.getS1().getName());
//          System.out.println("Marks: " + c1.getS1().getMarks());   	
//    	
//    	
    	
    	
    	
    	
    	
    	
    	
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
