package model;

// Superklasse for alle kjøretøy, klassene med enkel kjøretøy som eks motorsykkel er subklasser
public abstract class Vehicle {
    protected int id;
    protected int scrapyardId;
    protected String brand;
    protected String model;
    protected int yearModel;
    protected String regNumber;
    protected String chassisNumber;
    protected boolean driveable;
    protected int sellableWheels;

    public Vehicle(int id, int scrapyardId, String brand, String model, int yearModel,
                   String regNumber, String chassisNumber, boolean driveable, int sellableWheels) {
        this.id = id;
        this.scrapyardId = scrapyardId;
        this.brand = brand;
        this.model = model;
        this.yearModel = yearModel;
        this.regNumber = regNumber;
        this.chassisNumber = chassisNumber;
        this.driveable = driveable;
        this.sellableWheels = sellableWheels;
    }

    public int getId() { return id; }
    public int getScrapyardId() { return scrapyardId; }
    public boolean isDriveable() { return driveable; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYearModel() { return yearModel; }
    public String getRegNumber() { return regNumber; }
    public String getChassisNumber() { return chassisNumber; }
    public int getSellableWheels() { return sellableWheels; }

    @Override
    public String toString() {
        return brand + " " + model + " (" + yearModel + ")";
    }
}
