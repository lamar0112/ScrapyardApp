package model;

public class FossilCar extends Vehicle {
    private String fuelType;
    private int fuelAmount;

    public FossilCar(int id, int scrapyardId, String brand, String model, int yearModel,
                     String regNumber, String chassisNumber, boolean driveable,
                     int sellableWheels, String fuelType, int fuelAmount) {
        super(id, scrapyardId, brand, model, yearModel, regNumber, chassisNumber, driveable, sellableWheels);
        this.fuelType = fuelType;
        this.fuelAmount = fuelAmount;
    }

    public String getFuelType() { return fuelType; }
    public int getFuelAmount() { return fuelAmount; }

    @Override
    public String toString() {
        return super.toString() + " [FossilCar: " + fuelType + ", " + fuelAmount + "L]";
    }
}
