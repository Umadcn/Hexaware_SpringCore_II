package springcore.hexaware.SpringCore;

public class MobilePhone { // Outer Class
    private String model;
    private SimCard sim;

    public void setModel(String model) { this.model = model; }
    public void setSim(SimCard sim) { this.sim = sim; }

    // STATIC NESTED CLASS
    public static class SimCard { 
        private String network;
        public void setNetwork(String network) { this.network = network; }
        
        @Override
        public String toString() { return "SimCard [Network=" + network + "]"; }
    }

    @Override
    public String toString() {
        return "MobilePhone [Model=" + model + ", " + sim + "]";
    }
}