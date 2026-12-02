package Aufgabe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutovermietungTest {
    Autovermietung vermietung = new Autovermietung("Marke","Kennzeichen", 3);

    Auto auto1 = new Auto("BMW", "ZH-12345", 5);
    Auto auto2 = new Auto("Mercedes", "ZH-54321", 5);

    Boot boot1 = new Boot("Yamaha", "ZH-11111", 6);
    Boot boot2 = new Boot("Honda", "ZH-22222", 24);

    @BeforeEach
    public void setUp(){



        vermietung.fahrzeugHinzufuegen(auto1);
        vermietung.fahrzeugHinzufuegen(auto2);
        vermietung.fahrzeugHinzufuegen(boot1);
        vermietung.fahrzeugHinzufuegen(boot2);
    }


    @Test
    void sucheNachKennzeichen() {
        assertNull(vermietung.sucheNachKennzeichen("ZH-938373"));
        assertEquals(auto1,vermietung.sucheNachKennzeichen("ZH-12345"));
        assertNull(vermietung.sucheNachKennzeichen(""));
        assertEquals(auto1,vermietung.sucheNachKennzeichen("zh-12345"));
    }
    @Test
    void vermietung(){
        auto1.setVermietet(true);
        assertTrue( auto1.isVermietet());
        assertFalse(auto2.isVermietet());
    }


}