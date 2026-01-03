import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        List<Vehicle> vehicles = loadVehicles("vehicle_data.txt");

        ChargingStation station = new ChargingStation(0.32, 150, 0.9);
        double tripDistance = 250; // km

        try (PrintWriter writer = new PrintWriter("charging_report.csv")) {
            writer.println(
                    "Model,BatteryCapacity(kWh),CurrentCharge(%),Consumption(kWh/100km),EnergyNeeded(kWh),ChargingCost($)"
            );

            for (Vehicle v : vehicles) {
                double energyNeeded = TripCalculator.energyNeeded(tripDistance, v.getConsumption());
                double cost = TripCalculator.chargingCost(energyNeeded, station);

                writer.printf("%s,%.1f,%.1f,%.1f,%.2f,%.2f%n",
                        v.getModel(),
                        v.getBatteryCapacity(),
                        v.getCurrentCharge(),
                        v.getConsumption(),
                        energyNeeded,
                        cost
                );
            }

            System.out.println("Charging report generated successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<Vehicle> loadVehicles(String fileName) {
        List<Vehicle> vehicles = new ArrayList<>();

        try (InputStream is = Main.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (is == null) {
                throw new FileNotFoundException("Resource not found: " + fileName);
            }

            Scanner sc = new Scanner(is);


            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();

                if (line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }

                if (line.isEmpty()) continue;

                String[] parts = line.split(",");

                if (parts.length != 4) {
                    System.out.println("Invalid line skipped: " + line);
                    continue;
                }

                vehicles.add(new Vehicle(
                        parts[0],
                        Double.parseDouble(parts[1]),
                        Double.parseDouble(parts[2]),
                        Double.parseDouble(parts[3])
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return vehicles;
    }

}
