package main;

import db.VehicleRepository;
import file.FileHandler;
import model.Scrapyard;
import model.Vehicle;

import java.util.List;

// Denne koden starter/kjører programmet og lagrer alt til databasen
public class Main {
    public static void main(String[] args) {
        try {
            // Fikk hjelp fra ChatGPT (GPT-4-turbo) til å forstå og løse filsti-feil og "file not found" under testing
            FileHandler fileHandler = new FileHandler("resources/vehicles.txt");
            VehicleRepository repo = new VehicleRepository();

            List<Scrapyard> scrapyards = fileHandler.lesScrapyards();
            repo.lagreAlleScrapyards(scrapyards);

            List<Vehicle> kjoretoy = fileHandler.lesKjoretoy();
            repo.lagreAlle(kjoretoy);

            System.out.println("Scrapyards og kjøretøy er lagret i databasen.");
        } catch (Exception e) {
            System.out.println("Feil: " + e.getMessage());
        }

        //menyen min fra menu.java
        Menu meny = new Menu();
        meny.start();
    }
}
