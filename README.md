# ScrapyardApp

Konsollbasert Java-applikasjon laget som individuell eksamen i emnet **PGR112 Objektorientert programmering** ved Høyskolen Kristiania, juni 2025.

Appen holder oversikt over kjøretøy på et vraktomt («scrapyard»). Kjøretøy leses inn fra en tekstfil, lagres i en database, og kan deretter utforskes, filtreres og eksporteres via en menydrevet kommandolinje.

## Funksjonalitet

- Vis alle kjøretøy, eller filtrer på type (fossilbil, elbil, motorsykkel) eller på hvilket vraktomt de tilhører.
- Søk etter kjøretøy basert på registreringsnummer.
- Statistikk over antall kjøretøy per type.
- Eksporter kjøretøyoversikten til fil.
- Data leses fra `resources/vehicles.txt` og lagres i en database via et repository-lag.

## Teknologier og design

- Java, ren OOP uten rammeverk
- **Arv/polymorfi:** abstrakt klasse `Vehicle` med subklassene `FossilCar`, `ElectricCar` og `Motorcycle`
- **Repository-mønster:** `VehicleRepository` skiller databasetilgang fra domenemodellen
- Filhåndtering (`FileHandler`) for innlesing fra tekstfil
- JDBC mot MySQL (skjema i `scrapyard.sql`)

## Hva jeg lærte

- Modellere en klassehierarki med en abstrakt superklasse og konkrete subklasser med egne felt/oppførsel (arv og polymorfi i praksis).
- Skille ansvar mellom domenemodell, fillesing og databaselag i stedet for å samle alt i én klasse.
- Kombinere to datakilder (tekstfil-import og databaselagring) i samme flyt.

## Kjøre prosjektet lokalt

Krever en lokal MySQL-database satt opp med `scrapyard.sql`. Databasetilkoblingen i `VehicleRepository` bruker lokale utviklings-credentials (localhost, `root`/`root`) — dette var kun ment for lokal kjøring under eksamen, ikke for reell bruk.

```bash
# Sett opp databasen
mysql -u root -p < scrapyard.sql
```

Prosjektet ble utviklet i IntelliJ IDEA med MySQL Connector/J lagt til som prosjektbibliotek. Åpne mappen som et prosjekt i IntelliJ, legg til [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) som avhengighet, og kjør `main.Main`.

## Kontekst

Eksamensbesvarelsen ble levert individuelt.
