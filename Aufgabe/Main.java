package Aufgabe;

import java.util.Scanner;



public class Main {

    public static void main(String[] args) {

        Autovermietung vermietung = new Autovermietung("Marke","Kennzeichen", 3);

        Auto auto1 = new Auto("BMW", "ZH-12345", 5);
        Auto auto2 = new Auto("Mercedes", "ZH-54321", 5);

        Boot boot1 = new Boot("Yamaha", "ZH-11111", 6);
        Boot boot2 = new Boot("Honda", "ZH-22222", 24);

        vermietung.fahrzeugHinzufuegen(auto1);
        vermietung.fahrzeugHinzufuegen(auto2);
        vermietung.fahrzeugHinzufuegen(boot1);
        vermietung.fahrzeugHinzufuegen(boot2);

        Scanner scanner = new Scanner(System.in);
        boolean weiter = true;

        while (weiter) {
            System.out.println("=== Autovermietung Menü ===");
            System.out.println("[1] Alle Fahrzeuge anzeigen");
            System.out.println("[2] Fahrzeug mieten");
            System.out.println("[3] Fahrzeug zurückgeben");
            System.out.println("[4] Beenden");

            System.out.print("Auswahl: ");
            String eingabe = scanner.nextLine();

            switch (eingabe) {
                case "1":
                    vermietung.alleFahrzeugeAnzeigen();
                    break;
                case "2":
                    System.out.print("Kennzeichen eingeben: ");
                    String kennzeichen = scanner.nextLine();
                    Fahrzeug fahrzeug = vermietung.sucheNachKennzeichen(kennzeichen);
                    if (fahrzeug == null) {
                        System.out.println("Fahrzeug nicht gefunden!");
                    } else if (fahrzeug.isVermietet()) {
                        System.out.println("Fahrzeug ist bereits vermietet!");
                    } else {
                        fahrzeug.setVermietet(false);
                        System.out.println("Fahrzeug wurde gemietet!");
                        System.out.println("Preis pro Tag: " + fahrzeug.berechneMietPreisProTag());
                    }
                    break;
                case "3":
                    System.out.print("Kennzeichen eingeben: ");
                    kennzeichen = scanner.nextLine();
                    fahrzeug = vermietung.sucheNachKennzeichen(kennzeichen);
                    if (fahrzeug == null) {
                        System.out.println("Fahrzeug nicht gefunden!");
                    } else if (!fahrzeug.isVermietet()) {
                        System.out.println("Fahrzeug ist gar nicht vermietet!");
                    } else {
                        fahrzeug.setVermietet(false);
                        System.out.println("Fahrzeug wurde zurückgegeben!");
                    }
                    break;
                case "0":
                    weiter = false;
                    System.out.println("Programm wird beendet.");
                    break;
                default:
                    System.out.println("Ungültige Eingabe!");
            }
            System.out.println();
        }
        scanner.close();
    }
}