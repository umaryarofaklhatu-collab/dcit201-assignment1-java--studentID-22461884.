// Name: Umar Fakihatu Yaro | Student ID: 22461884 | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        double distanceKm = 20.0;

        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.0, true),
            new IntercityBus("GT-2020-22", 45, 25.0, "STC"),
            new VipBus("GN-9999-24", 35, 25.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n", distanceKm, v.calculateFare(distanceKm));
        }
    }
}
