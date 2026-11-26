package Aufgabe;

public class Auto extends Fahrzeug {
    public Auto(String marke, String kennzeichen, int sitzplaetze) {
        super(marke, kennzeichen, sitzplaetze);
    }
    public double berechneMietPreisProTag() {
        return 30 + getSitzplaetze() * 5;
    }
}
