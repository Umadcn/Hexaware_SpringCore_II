package springcore.hexaware.SpringCore;

import org.springframework.beans.factory.annotation.Autowired;

public class Car {
	
	@Autowired
	 private Engine e;

    public void drive() {
        if (e != null) {
            e.start();
            System.out.println("Car is moving!");
        } else {
            System.out.println("Error: Engine not injected!");
        }
    }
}
