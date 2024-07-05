package projekat;

import org.junit.jupiter.api.AfterEach; 
import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test; 
import projekat.Sobe; 
import entiteti.Soba; 
import enumi.TipSobe; 
import enumi.Zauzetost;
import static org.junit.jupiter.api.Assertions.assertEquals; 
import static org.junit.jupiter.api.Assertions.assertNull;
public class SobeTest { 
	
	private Sobe sobe; 
	private Soba soba;
	
	
@BeforeEach
public void setUp() {
    sobe = Sobe.getInstance();
    soba = new Soba(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
    
    sobe.DodajSobu(TipSobe.JEDNOKREVETNA);
}

@Test
public void testDodajSobu() {
    sobe.DodajSobu(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
    assertEquals(TipSobe.JEDNOKREVETNA, sobe.getVrsta(soba.getID()));
}

@Test
public void testMakniSobu() {
    sobe.DodajSobu(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
    sobe.MakniSobu(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
    assertNull(sobe.getVrsta(soba.getID()));
}

@Test
public void testGetVrsta() {
    sobe.DodajSobu(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
    assertEquals(TipSobe.JEDNOKREVETNA, sobe.getVrsta(soba.getID()));
}


@Test
public void testClearAll() {
	sobe.DodajSobu(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
	sobe.clearAll();
	assertNull(sobe.getVrsta(soba.getID()));
}

@Test
public void testGetInstance() {
	assertEquals(sobe, Sobe.getInstance());
}

@Test
public void testsetVrsta() {
	sobe.DodajSobu(TipSobe.JEDNOKREVETNA, Zauzetost.SLOBODNA);
	sobe.setVrsta(soba.getID(), TipSobe.DVOKREVETNA);
	assertEquals(TipSobe.DVOKREVETNA, sobe.getVrsta(soba.getID()));
}





@AfterEach
public void tearDown() {
    sobe.clearAll();
}


}
