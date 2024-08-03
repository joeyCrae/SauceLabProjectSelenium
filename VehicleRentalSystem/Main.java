package VehicleRentalSystem;

public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[]{
                new Car("CAR001", "GT102210", 290.50, "Mercedes"),
                new Bike("BIKE001", "HJ11245", 50.0, "Buzanga", true),
                new Truck("TRUCK001", "JK58G55", 1280.0, "Man", 125)
        };


        for (Vehicle vehicle : vehicles) {
            double cost = vehicle.calculateRentalCost(7);
            System.out.println(vehicle.getVehicleType() + " with license " + vehicle.getLicenseNumber() +
                    " costs $" + cost + " for " + 7 + " days.");
        }
    }

}
