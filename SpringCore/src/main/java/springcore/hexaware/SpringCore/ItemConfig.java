package springcore.hexaware.SpringCore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;



@Configuration
public class ItemConfig {


	    // Singleton: Spring creates exactly ONE instance for the entire application
	    @Bean
	    @Scope("singleton") 
	    public Item singletonItem() {
	        return new Item();
	    }

	    // Prototype: Spring creates a NEW instance every time you call getBean()
	    @Bean
	    @Scope("prototype")
	    public Item prototypeItem() {
	        return new Item();
	    }
	
}
