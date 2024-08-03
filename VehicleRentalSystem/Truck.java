package VehicleRentalSystem;

public class Truck extends Vehicle {

    private String brand; //Unique attribute showing the brand of the truck
    private double loadCapacity; //Unique attribute showing the load capacity of the  truck

    public Truck(String vehicleType, String licenseNumber, double rentalRatePerDay, String brand, double loadCapacity) {
        super(vehicleType, licenseNumber, rentalRatePerDay);
        this.brand = brand;
        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public Double calculateRentalCost(int days) {
        return super.calculateRentalCost(days);
    }
}
