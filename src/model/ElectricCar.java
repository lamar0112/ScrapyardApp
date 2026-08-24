package model;

public class ElectricCar extends Vehicle {
    private int batteryCapacity;
    private int chargeLevel;

    public ElectricCar(int id, int scrapyardId, String brand, String model, int yearModel,
                       String regNumber, String chassisNumber, boolean driveable,
                       int sellableWheels, int batteryCapacity, int chargeLevel) {
        super(id, scrapyardId, brand, model, yearModel, regNumber, chassisNumber, driveable, sellableWheels);
        this.batteryCapacity = batteryCapacity;
        this.chargeLevel = chargeLevel;
    }

    public int getBatteryCapacity() { return batteryCapacity; }
    public int getChargeLevel() { return chargeLevel; }

    @Override
    public String toString() {
        return super.toString() + " [ElectricCar: " + chargeLevel + "% of " + batteryCapacity + "kWh]";
    }
}
