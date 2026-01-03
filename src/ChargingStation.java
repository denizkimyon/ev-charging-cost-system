public class ChargingStation {
    private final double pricePerKWh;
    private final double maxPower;
    private final double efficiency;

    public ChargingStation(double pricePerKWh, double maxPower, double efficiency) {
        this.pricePerKWh = pricePerKWh;
        this.maxPower = maxPower;
        this.efficiency = efficiency;
    }

    public double getEffectivePower() {
        return maxPower * efficiency;
    }

    public double getPricePerKWh() {
        return pricePerKWh;
    }
}
