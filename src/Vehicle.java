public class Vehicle {
    private String model;
    private double batteryCapacity;
    private double currentCharge;
    private double consumption;

    public Vehicle(String model, double batteryCapacity, double currentCharge, double consumption) {
        this.model = model;
        this.batteryCapacity = batteryCapacity;
        this.currentCharge = currentCharge;
        this.consumption = consumption;
    }

    public String getModel() {
        return model;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public double getCurrentCharge() {
        return currentCharge;
    }

    public double getConsumption() {
        return consumption;
    }
}


