package springcore.hexaware.SpringCore;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class CloudServer {
    private String serverId;
    private String region;

    public CloudServer() {
        System.out.println("1. CloudServer constructor called: Object created.");
    }

    // Getters and Setters
    public String getServerId() {
        return serverId;
    }

    public void setServerId(String serverId) {
        System.out.println("2. setServerId called: Injecting value -> " + serverId);
        this.serverId = serverId;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        System.out.println("2. setRegion called: Injecting value -> " + region);
        this.region = region;
    }

    // --- LIFECYCLE METHODS ---

    // This will act as our init-method
    @PostConstruct
    public void bootUp() {
        System.out.println("3. init-method (bootUp) called: Starting server services for " + serverId + " in " + region + "...");
    }

    // This will act as our destroy-method
    @PreDestroy
    public void shutDown() {
        System.out.println("4. destroy-method (shutDown) called: Safely disconnecting server " + serverId + ". Goodbye!");
    }

    @Override
    public String toString() {
        return "CloudServer [Server ID=" + serverId + ", Region=" + region + "]";
    }
}