public class TripCalculator {

    public static double energyNeeded(double distanceKm, double consumption) {
        return (distanceKm / 100.0) * consumption;
    }

    public static double chargingTime(double energyNeeded, ChargingStation station) {
        return energyNeeded / station.getEffectivePower();
    }

    public static double chargingCost(double energyNeeded, ChargingStation station) {
        return energyNeeded * station.getPricePerKWh();
    }
}

