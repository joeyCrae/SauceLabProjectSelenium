package VehicleRentalSystem;

public class Bike extends Vehicle {
    private String brand;
    private boolean hasCarrier;


    public Bike(String vehicleType, String licenseNumber, double rentalRatePerDay, String brand, boolean hasCarrier) {
        super(vehicleType, licenseNumber, rentalRatePerDay);
        this.brand = brand;
        this.hasCarrier = hasCarrier;
    }

    public boolean getHasCarrier() {
        return hasCarrier;
    }

    public void setHasCarrier(boolean hasCarrier) {
        this.hasCarrier = hasCarrier;
    }

    @Override
    public Double calculateRentalCost(int days) {
        return super.calculateRentalCost(days);
    }
}
