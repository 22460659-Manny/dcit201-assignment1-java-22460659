
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 10.00, "Accra to Madina"),
            new Taxi("GW-5678-25", 20.00, true),
            new IntercityBus("GT-9012-26", 40, 50.00, "STC"),
            new VipBus("GA-3456-27", 30, 80.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: GHS " +
                    vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}
