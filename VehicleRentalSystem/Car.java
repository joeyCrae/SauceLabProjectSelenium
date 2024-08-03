package VehicleRentalSystem;

public class Car extends Vehicle{
    private String brand; // Unique attribute showing the brand of the car

    public Car(String vehicleType, String licenseNumber, double rentalRatePerDay, String brand) {
        super(vehicleType, licenseNumber, rentalRatePerDay);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public Double calculateRentalCost(int days) {
        return super.calculateRentalCost(days);
    }
}
