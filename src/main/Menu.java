package main;

import db.VehicleRepository;
import model.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// meny klassen min
public class Menu {

    private final VehicleRepository repo;
    private final Scanner scanner;

    public Menu() {
        this.repo = new VehicleRepository();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean fortsett = true;

        while (fortsett) {
            System.out.println("\n--- HOVEDMENY ---");
            System.out.println("1. Vis alle kjøretøy");
            System.out.println("2. Vis fossilbiler");
            System.out.println("3. Vis elbiler");
            System.out.println("4. Vis motorsykler");
            System.out.println("5. Vis kjøretøy fra valgt scrapyard");
            System.out.println("6. Vis statistikk");
            System.out.println("7. Søk etter registreringsnummer");
            System.out.println("8. Eksporter kjøretøy til fil");
            System.out.println("0. Avslutt");
            System.out.print("Ditt valg: ");

            String valg = scanner.nextLine();

            switch (valg) {
                case "1" -> visAlle();
                case "2" -> visFossil();
                case "3" -> visElbil();
                case "4" -> visMotor();
                case "5" -> visFraScrapyard();
                case "6" -> visStatistikk();
                case "7" -> sokRegNummer();
                case "8" -> eksporterTilFil();
                case "0" -> {
                    System.out.println("Avslutter programmet.");
                    fortsett = false;
                }
                default -> System.out.println("Ugyldig valg.");
            }
        }
    }

    private void visAlle() {
        List<Vehicle> liste = repo.hentAlleKjoretoy();
        skrivUt(liste);
    }

    private void visFossil() {
        List<Vehicle> liste = repo.hentAlleKjoretoy();
        skrivUt(liste.stream().filter(v -> v instanceof FossilCar).toList());
    }

    private void visElbil() {
        List<Vehicle> liste = repo.hentAlleKjoretoy();
        skrivUt(liste.stream().filter(v -> v instanceof ElectricCar).toList());
    }

    private void visMotor() {
        List<Vehicle> liste = repo.hentAlleKjoretoy();
        skrivUt(liste.stream().filter(v -> v instanceof Motorcycle).toList());
    }

    private void visFraScrapyard() {
        System.out.print("Skriv inn scrapyard ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        List<Vehicle> liste = repo.hentAlleKjoretoy();
        skrivUt(liste.stream().filter(v -> v.getScrapyardId() == id).toList());
    }
    // Fikk hjelp fra ChatGPT (GPT-4-turbo) til å telle forekomster med instanceof + stream
    private void visStatistikk() {
        List<Vehicle> liste = repo.hentAlleKjoretoy();

        long antFossil = liste.stream().filter(v -> v instanceof FossilCar).count();
        long antEl = liste.stream().filter(v -> v instanceof ElectricCar).count();
        long antMoto = liste.stream().filter(v -> v instanceof Motorcycle).count();

        System.out.println("\nStatistikk:");
        System.out.println("- Fossilbiler: " + antFossil + " stk");
        System.out.println("- Elbiler: " + antEl + " stk");
        System.out.println("- Motorsykler: " + antMoto + " stk\n");
    }
    // Fikk hjelp fra ChatGPT (GPT-4-turbo) til å håndtere equalsIgnoreCase i filter + feilhåndtering
    private void sokRegNummer() {
        System.out.print("Skriv inn registreringsnummer: ");
        String reg = scanner.nextLine().trim().toLowerCase();

        List<Vehicle> liste = repo.hentAlleKjoretoy();
        List<Vehicle> treff = liste.stream()
                .filter(v -> v.getRegNumber().toLowerCase().equals(reg))
                .toList();

        if (treff.isEmpty()) {
            System.out.println("Ingen kjøretøy funnet med det registreringsnummeret.");
        } else {
            treff.forEach(System.out::println);
        }
    }
    // Fikk hjelp fra ChatGPT (GPT-4-turbo) til å forstå BufferedWriter og filhåndtering
    private void eksporterTilFil() {
        List<Vehicle> liste = repo.hentAlleKjoretoy();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("eksport.txt"))) {
            for (Vehicle v : liste) {
                writer.write(v.toString());
                writer.newLine();
            }
            System.out.println("Kjøretøy er eksportert til eksport.txt");
        } catch (IOException e) {
            System.out.println("Feil ved skriving til fil: " + e.getMessage());
        }
    }

    private void skrivUt(List<Vehicle> liste) {
        if (liste.isEmpty()) {
            System.out.println("Ingen kjøretøy funnet.");
        } else {
            for (Vehicle v : liste) {
                System.out.println(v);
            }
        }
    }
}
