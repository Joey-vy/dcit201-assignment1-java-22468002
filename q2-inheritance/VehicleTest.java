// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 2 (Inheritance)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = new Vehicle[5];
        fleet[0] = new Vehicle("GR-0001-24", 10, 3.00);
        fleet[1] = new Trotro("GR-1234-24", 15, 2.00, "Circle - Madina");
        fleet[2] = new Taxi("GT-5678-23", 5.00, true);
        fleet[3] = new IntercityBus("AS-4321-22", 60, 20.00, "OA Travel");
        fleet[4] = new VipBus("GW-9999-25", 45, 20.00, "VIP Jeoun", true);

        double km = 20;
        System.out.println("Fares for a " + km + " km trip");
        System.out.println("----------------------------------");

        for (int i = 0; i < fleet.length; i++) {
            System.out.println(fleet[i].getDetails());
            System.out.println("   Fare: GHS " + String.format("%.2f", fleet[i].calculateFare(km)));
        }

        Taxi plainTaxi = new Taxi("GT-1111-23", 5.00, false);
        System.out.println("");
        System.out.println(plainTaxi.getDetails());
        System.out.println("   Fare: GHS " + String.format("%.2f", plainTaxi.calculateFare(km)));
    }
}