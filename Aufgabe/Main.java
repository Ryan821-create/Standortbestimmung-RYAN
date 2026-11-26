package Aufgabe;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Autovermietung autovermietung = new Autovermietung();
        //TODO: hier konkrete Fahrzeige erstellen und hinzufügen

        Scanner scanner = new Scanner(System.in);
        boolean weiter = true;

        while (weiter){
            System.out.println("=== Autovermietung Menü ===");
            System.out.println("[1] Alle verzeuge Hinzufügen");
            System.out.println("[2] Fahrzeug mieten anhand Kennzeichen");
            System.out.println("[3] Fahrzeug zurückgeben anhand Kennzeichen");
            System.out.println("[0] Beenden");
            System.out.println("Auswahl:  ");

            String eingabe = scanner.nextLine();

            switch (eingabe){
                case "1" :
                    //TODO: Hier Logik einfügen
                    break;
                case "2" :
                    //TODO: Hier Logik einfügen
                    break;
                case "3" :
                    //TODO: Hier Logik einfügen
                    break;
                case "0" :
                    weiter = false;
                    System.out.println("Programm wird beendet");
                    break;
                default:
                    System.out.println("Ungültige EIngabe, bitte erneut versuchen");
                    break;
            }
            System.out.println();
        }
        scanner.close();
    }
}
