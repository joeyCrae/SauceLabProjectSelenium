package VehicleRentalSystem;

public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[]{
                new Car("CAR001", "GT102210", 290.50, "Mercedes"),
                new Bike("BIKE001", "HJ11245", 50.0, "Buzanga", true),
                new Truck("TRUCK001", "JK58G55", 1280.0, "Man", 125),
                new Car("CAR002", "AS44564", 12380.3, "Toyota"),
                new Bike("BIKE002", "JH45245", 557.23, "Rucashi", true),
                new Truck("TRUCK002", "OK24568", 4456.0, "Lengthers", 108)
                new Car("CAR003", "LO52456", 11570.50, "BMW"),
                new Bike("BIKE003", "DP52856", 1445.0, "BMX", false),
                new Truck("TRUCK003", "DK25638", 9500.65, "Daewoo", 112)
        };


        for (Vehicle vehicle : vehicles) {
            double cost = vehicle.calculateRentalCost(7);
            System.out.println(vehicle.getVehicleType() + " with license " + vehicle.getLicenseNumber() +
                    " costs $" + cost + " for " + 7 + " days.");
        }
    }

}
