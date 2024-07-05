package loadovanje;

import org.junit.jupiter.api.Test;
import loadovanje.LoadovanjeCijenovnika;
import entiteti.Cjenovnik;

public class LoadovanjeCijenovnikaTest {

    @Test
    public void testWriteCijenovnik() {
        Cjenovnik c = new Cjenovnik(); 
        LoadovanjeCijenovnika.writeCijenovnik(c);
    }

   

    @Test
    public void testLoadCijenovnici() {
        LoadovanjeCijenovnika.loadCijenovnici();
    }
}
