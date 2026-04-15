package springcore.hexaware.SpringCore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServerConfig {

    // Map the init and destroy methods inside the annotation
    @Bean(initMethod = "bootUp", destroyMethod = "shutDown")
    public CloudServer javaServer() {
        CloudServer server = new CloudServer();
        // Manual setter injection
        server.setServerId("SRV-JAVA-999");
        server.setRegion("eu-west-2");
        return server;
    }
}