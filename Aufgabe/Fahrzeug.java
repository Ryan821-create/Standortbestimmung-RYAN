package Aufgabe;

public abstract class Fahrzeug implements Versicherbar {

    private String marke;
    private String kennzeichen;
    private int sitzplaetze;
    private boolean vermietet;


    public Fahrzeug(String marke, String kennzeichen, int sitzplaetze) {

        this.marke = marke;
        this.kennzeichen = kennzeichen;
        this.sitzplaetze = sitzplaetze;
        this.vermietet = false;

    }

    public Fahrzeug() {

    }

    public abstract double berechneMietPreisProTag();

    public double berechneVersicherungsPraemie() {

        return 200 + sitzplaetze * 0.05;

    }

    public String getMarke() {
        return marke;
    }

    public void setMarke(String marke) {
        this.marke = marke;
    }

    public String getKennzeichen() {
        return kennzeichen;
    }

    public void setKennzeichen(String kennzeichen) {
        this.kennzeichen = kennzeichen;
    }

    public int getSitzplaetze() {
        return sitzplaetze;
    }

    public void setSitzplaetze(int sitzplaetze) {
        this.sitzplaetze = sitzplaetze;
    }

    public boolean isVermietet() {
        return vermietet;
    }

    public void setVermietet(boolean vermietet) {
        this.vermietet = vermietet;
    }
}