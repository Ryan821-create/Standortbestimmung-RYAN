package Aufgabe;

public class Boot extends Fahrzeug {
    public Boot(String marke, String kennzeichen, int sitzplaetze) {
        super(marke, kennzeichen, sitzplaetze);
    }
    public double berechneMietPreisProTag() {
        return 30 + getSitzplaetze() * 5;
    }
}
