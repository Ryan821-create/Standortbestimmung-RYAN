package Aufgabe;

import java.util.ArrayList;

public class Autovermietung extends Fahrzeug{

    ArrayList<Fahrzeug> fahrzeuge = new ArrayList<>();

    public Autovermietung(String marke, String kennzeichen, int sitzplaetze) {
        super(marke, kennzeichen, sitzplaetze);
    }


    public void fahrzeugHinzufuegen(Fahrzeug fahrzeug) {

        fahrzeuge.add(fahrzeug);

    }

    public void alleFahrzeugeAnzeigen() {

        for (Fahrzeug fahrzeug : fahrzeuge) {

            System.out.println("Marke: " + fahrzeug.getMarke());
            System.out.println("Kennzeichen: " + fahrzeug.getKennzeichen());
            System.out.println("Sitzplätze: " + fahrzeug.getSitzplaetze());

            if (fahrzeug.isVermietet()) {
                System.out.println("Status: Vermietet");
            } else {
                System.out.println("Status: Verfügbar");
            }

            System.out.println("Mietpreis: " + fahrzeug.berechneMietPreisProTag());
            System.out.println("Versicherung: " + fahrzeug.berechneVersicherungsPraemie());
            System.out.println("----------------------");
        }
    }

    public Fahrzeug sucheNachKennzeichen(String kennzeichen) {

        for (Fahrzeug fahrzeug : fahrzeuge) {

            if (fahrzeug.getKennzeichen().equalsIgnoreCase(kennzeichen)) {
                return fahrzeug;
            }
        }
        return null;

    }

    @Override
    public double berechneMietPreisProTag() {
        return 0;
    }
}
