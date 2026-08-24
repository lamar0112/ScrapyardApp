package model;

public class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    private int engineCapacity;
    private boolean modified;
    private int numberOfWheels;

    public Motorcycle(int id, int scrapyardId, String brand, String model, int yearModel,
                      String regNumber, String chassisNumber, boolean driveable,
                      int sellableWheels, boolean hasSidecar, int engineCapacity,
                      boolean modified, int numberOfWheels) {
        super(id, scrapyardId, brand, model, yearModel, regNumber, chassisNumber, driveable, sellableWheels);
        this.hasSidecar = hasSidecar;
        this.engineCapacity = engineCapacity;
        this.modified = modified;
        this.numberOfWheels = numberOfWheels;
    }

    public boolean hasSidecar() { return hasSidecar; }
    public int getEngineCapacity() { return engineCapacity; }
    public boolean isModified() { return modified; }
    public int getNumberOfWheels() { return numberOfWheels; }

    @Override
    public String toString() {
        return super.toString() + " [Motorcycle: " + engineCapacity + "cc, wheels=" + numberOfWheels + "]";
    }
}