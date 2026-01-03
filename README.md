# EV Charging Cost & Trip Planning System (Java)

An advanced Java console application that simulates electric vehicle (EV) charging costs and trip energy planning.  
The system reads vehicle data from a file, calculates energy requirements for a trip, estimates charging time and cost based on a charging station, and exports the results to a CSV report compatible with Excel.

---

##  Project Overview

This project is designed to demonstrate software engineering skills applied to real-world electric vehicle scenarios.  
It models vehicles, charging stations, and trip calculations using object-oriented principles.

Key goals of the project:
- Simulate EV energy consumption for a given trip
- Estimate charging time and cost using realistic charging station parameters
- Practice file input/output and data processing
- Generate structured reports in CSV format

---

##  Features

- Object-Oriented Design (Vehicle, ChargingStation, TripCalculator)
- File-based input for vehicle data
- Energy consumption calculation based on distance
- Charging time estimation using station power and efficiency
- Charging cost calculation
- CSV report generation (Excel-compatible)

---

##  Project Structure

ev-charging-cost-system/
├── src/
│ ├── Main.java
│ ├── Vehicle.java
│ ├── ChargingStation.java
│ └── TripCalculator.java
│
├── resources/
│ └── vehicle_data.txt
│
├── charging_report.csv
└── README.md


---

##  Input File Format (`vehicle_data.txt`)

Each line represents one electric vehicle in the following format:

Model,BatteryCapacity(kWh),CurrentCharge(%),Consumption(kWh/100km)



Example:
Tesla Model 3,75,30,15
Ford Mustang Mach-E,88,45,18

---

##  How It Works

1. Vehicle data is read from `vehicle_data.txt`
2. A charging station is defined with:
    - Price per kWh
    - Maximum charging power
    - Efficiency
3. The system calculates:
    - Energy required for the trip
    - Estimated charging time
    - Total charging cost
4. Results are exported to `charging_report.csv`

---
##  Data Model

The project uses a `Vehicle` class to represent electric vehicles.
Each vehicle includes the following attributes:

- `model` – Vehicle model name
- `batteryCapacity` – Total battery capacity in kWh
- `currentCharge` – Current battery charge percentage
- `consumption` – Energy consumption in kWh per 100 km

Getter methods are implemented to ensure proper encapsulation and clean object-oriented design.

---
##  Output Example

The program generates a CSV report named `charging_report.csv`
containing detailed charging and cost information for each vehicle.

```csv
Model,BatteryCapacity(kWh),CurrentCharge(%),Consumption(kWh/100km),EnergyNeeded(kWh),ChargingCost($)
Tesla Model 3,75,30,15,52.50,9.45
Ford Mustang Mach-E,88,45,18,48.40,11.22
```


---

##  How to Run

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Ensure `vehicle_data.txt` is located under the `resources` directory
4. Run `Main.java`
5. View the generated `charging_report.csv` in the project root

---

##  Concepts Demonstrated

- Object-Oriented Programming (OOP)
- File Input/Output
- Data parsing and validation
- Real-world problem modeling
- Clean and modular code structure

---



