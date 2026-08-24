package db;

import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// For feilmeldingen "No suitable driver found", fikk jeg hjelp fra ChatGPT (GPT-4-turbo) til å legge til riktig JDBC-driver
public class VehicleRepository {
    private final String url = "jdbc:mysql://localhost:3306/ScrapyardDB";
    private final String user = "root";
    private final String password = "root";

    public void lagreAlle(List<Vehicle> liste) {
        for (Vehicle v : liste) {
            if (v instanceof FossilCar f) lagreFossilCar(f);
            else if (v instanceof ElectricCar e) lagreElectricCar(e);
            else if (v instanceof Motorcycle m) lagreMotorcycle(m);
        }
    }

    public void lagreFossilCar(FossilCar b) {
        String sql = "INSERT IGNORE INTO FossilCar VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, b.getId());
            stmt.setString(2, b.getBrand());
            stmt.setString(3, b.getModel());
            stmt.setInt(4, b.getYearModel());
            stmt.setString(5, b.getRegNumber());
            stmt.setString(6, b.getChassisNumber());
            stmt.setBoolean(7, b.isDriveable());
            stmt.setInt(8, b.getSellableWheels());
            stmt.setInt(9, b.getScrapyardId());
            stmt.setString(10, b.getFuelType());
            stmt.setInt(11, b.getFuelAmount());
            stmt.executeUpdate();
        } catch (SQLException e) {
            // Fikk hjelp av ChatGPT (GPT-4-turbo) til å forstå "Access denied for user" og løse det med korrekt bruker/pass
            System.out.println("Feil ved lagring fossilbil: " + e.getMessage());
        }
    }

    public void lagreElectricCar(ElectricCar b) {
        String sql = "INSERT IGNORE INTO ElectricCar VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, b.getId());
            stmt.setString(2, b.getBrand());
            stmt.setString(3, b.getModel());
            stmt.setInt(4, b.getYearModel());
            stmt.setString(5, b.getRegNumber());
            stmt.setString(6, b.getChassisNumber());
            stmt.setBoolean(7, b.isDriveable());
            stmt.setInt(8, b.getSellableWheels());
            stmt.setInt(9, b.getScrapyardId());
            stmt.setInt(10, b.getBatteryCapacity());
            stmt.setInt(11, b.getChargeLevel());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Feil ved lagring elbil: " + e.getMessage());
        }
    }

    public void lagreMotorcycle(Motorcycle m) {
        String sql = "INSERT IGNORE INTO Motorcycle VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, m.getId());
            stmt.setString(2, m.getBrand());
            stmt.setString(3, m.getModel());
            stmt.setInt(4, m.getYearModel());
            stmt.setString(5, m.getRegNumber());
            stmt.setString(6, m.getChassisNumber());
            stmt.setBoolean(7, m.isDriveable());
            stmt.setInt(8, m.getSellableWheels());
            stmt.setInt(9, m.getScrapyardId());
            stmt.setBoolean(10, m.hasSidecar());
            stmt.setInt(11, m.getEngineCapacity());
            stmt.setBoolean(12, m.isModified());
            stmt.setInt(13, m.getNumberOfWheels());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Feil ved lagring motorsykkel: " + e.getMessage());
        }
    }

    public void lagreScrapyard(Scrapyard s) {
        String sql = "INSERT IGNORE INTO Scrapyard VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, s.getId());
            stmt.setString(2, s.getName());
            stmt.setString(3, s.getAddress());
            stmt.setString(4, s.getPhone());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Feil ved lagring scrapyard: " + e.getMessage());
        }
    }

    public void lagreAlleScrapyards(List<Scrapyard> liste) {
        for (Scrapyard s : liste) {
            lagreScrapyard(s);
        }
    }

    public List<Vehicle> hentAlleKjoretoy() {
        List<Vehicle> liste = new ArrayList<>();

        String sqlFossil = "SELECT * FROM FossilCar";
        String sqlElectric = "SELECT * FROM ElectricCar";
        String sqlMoto = "SELECT * FROM Motorcycle";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            try (PreparedStatement stmt = conn.prepareStatement(sqlFossil);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(new FossilCar(
                            rs.getInt("VehicleID"),
                            rs.getInt("ScrapyardID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getInt("YearModel"),
                            rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"),
                            rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"),
                            rs.getString("FuelType"),
                            rs.getInt("FuelAmount")
                    ));
                }
            }

            try (PreparedStatement stmt = conn.prepareStatement(sqlElectric);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(new ElectricCar(
                            rs.getInt("VehicleID"),
                            rs.getInt("ScrapyardID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getInt("YearModel"),
                            rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"),
                            rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"),
                            rs.getInt("BatteryCapacity"),
                            rs.getInt("ChargeLevel")
                    ));
                }
            }

            try (PreparedStatement stmt = conn.prepareStatement(sqlMoto);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Motorcycle(
                            rs.getInt("VehicleID"),
                            rs.getInt("ScrapyardID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getInt("YearModel"),
                            rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"),
                            rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"),
                            rs.getBoolean("HasSidecar"),
                            rs.getInt("EngineCapacity"),
                            rs.getBoolean("IsModified"),
                            rs.getInt("NumberOfWheels")
                    ));
                }
            }

        } catch (SQLException e) {
            // Feilmeldingen "Column not found" ble forklart og løst med hjelp fra ChatGPT (GPT-4-turbo)
            System.out.println("Feil ved henting: " + e.getMessage());
        }

        return liste;
    }
}