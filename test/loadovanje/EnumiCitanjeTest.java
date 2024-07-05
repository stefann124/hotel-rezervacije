package loadovanje;

import org.junit.jupiter.api.Test;
import loadovanje.EnumiCitanje;
import enumi.Zauzetost;
import enumi.TipSobe;
import enumi.Pol;
import enumi.Status;
import enumi.Dusluge;
import enumi.VrstaKorisnika;
import enumi.OsobinaSobe;

public class EnumiCitanjeTest {

    @Test
    public void testCitajZauzetost() {
        String zauzetost = "SLOBODNA"; 
        EnumiCitanje.citajZauzetost(zauzetost);
    }

    @Test
    public void testCitajTipSobe() {
        String tipSobe = "Jednokrevetna(1)"; 
        EnumiCitanje.citajTipSobe(tipSobe);
    }

    @Test
    public void testCitajPol() {
        String pol = "MUSKO"; 
        EnumiCitanje.citajPol(pol);
    }

    @Test
    public void testCitajStatus() {
        String status = "NA_CEKANJU"; 
        EnumiCitanje.citajStatus(status);
    }

    @Test
    public void testCitajDusluge() {
        String dusluge = "DORUCAK"; 
        EnumiCitanje.citajDusluge(dusluge);
    }

    @Test
    public void testCitajVrstaKorisnika() {
        String vrstaKorisnika = "GOST"; 
        EnumiCitanje.citajVrstaKorisnika(vrstaKorisnika);
    }

    @Test
    public void testCitajOsobinaSobe() {
        String osobinaSobe = "TV"; 
        EnumiCitanje.citajOsobinaSobe(osobinaSobe);
    }
}

