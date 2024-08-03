package VehicleRentalSystem;

public class Vehicle {

    private String vehicleType;
    private String licenseNumber;
    private Double rentalRatePerDay;

    public Vehicle(String vehicleType, String licenseNumber, Double rentalRatePerDay){
        this.vehicleType = vehicleType;
        this.licenseNumber = licenseNumber;
        this.rentalRatePerDay = rentalRatePerDay;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public Double getRentalRatePerDay() {
        return rentalRatePerDay;
    }

    public void setRentalRatePerDay(Double rentalRatePerDay) {
        this.rentalRatePerDay = rentalRatePerDay;
    }


    //Calculate rental cost to be overridden by car, bike and truck classes
    public Double calculateRentalCost(int days){
        return getRentalRatePerDay() * days;
    }
}
