package file;

import model.*;
import java.io.*;
import java.util.*;

public class FileHandler {
    private String path;

    public FileHandler(String path) {
        this.path = path;
    }

    public List<Scrapyard> lesScrapyards() throws FileNotFoundException {
        List<Scrapyard> liste = new ArrayList<>();
        Scanner scanner = new Scanner(new File(path));

        int antall = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < antall; i++) {
            int id = Integer.parseInt(scanner.nextLine());
            String navn = scanner.nextLine();
            String adresse = scanner.nextLine();
            String telefon = scanner.nextLine();
            liste.add(new Scrapyard(id, navn, adresse, telefon));
            scanner.nextLine(); // ---
        }
        return liste;
    }

    public List<Vehicle> lesKjoretoy() throws FileNotFoundException {
        List<Vehicle> liste = new ArrayList<>();
        Scanner scanner = new Scanner(new File(path));

        int antallScrapyards = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < antallScrapyards * 5; i++) scanner.nextLine();

        int antallKjoretoy = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < antallKjoretoy; i++) {
            int id = Integer.parseInt(scanner.nextLine());
            int scrapyardId = Integer.parseInt(scanner.nextLine());
            String type = scanner.nextLine();
            String brand = scanner.nextLine();
            String model = scanner.nextLine();
            int year = Integer.parseInt(scanner.nextLine());
            String reg = scanner.nextLine();
            String chassis = scanner.nextLine();
            boolean driveable = Boolean.parseBoolean(scanner.nextLine());
            int wheels = Integer.parseInt(scanner.nextLine());

            switch (type) {
                case "FossilCar" -> {
                    String fuel = scanner.nextLine();
                    int fuelAmount = Integer.parseInt(scanner.nextLine());
                    liste.add(new FossilCar(id, scrapyardId, brand, model, year, reg, chassis, driveable, wheels, fuel, fuelAmount));
                }
                case "ElectricCar" -> {
                    int battery = Integer.parseInt(scanner.nextLine());
                    int charge = Integer.parseInt(scanner.nextLine());
                    liste.add(new ElectricCar(id, scrapyardId, brand, model, year, reg, chassis, driveable, wheels, battery, charge));
                }
                case "Motorcycle" -> {
                    boolean sidecar = Boolean.parseBoolean(scanner.nextLine());
                    int engine = Integer.parseInt(scanner.nextLine());
                    boolean mod = Boolean.parseBoolean(scanner.nextLine());
                    int countWheels = Integer.parseInt(scanner.nextLine());
                    liste.add(new Motorcycle(id, scrapyardId, brand, model, year, reg, chassis, driveable, wheels, sidecar, engine, mod, countWheels));
                }
            }
            scanner.nextLine(); // ---
        }
        return liste;
    }
}
