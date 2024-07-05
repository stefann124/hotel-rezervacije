package projekat;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import enumi.Dusluge;

class DodatneUslugeTest {
	
	private DodatneUsluge dodatneUsluge;
	
	@BeforeEach
	public void setUp() {
		dodatneUsluge = DodatneUsluge.getInstance();
		dodatneUsluge.dodajUslugu(Dusluge.DORUCAK);
		dodatneUsluge.dodajUslugu(Dusluge.RUCAK);
		dodatneUsluge.dodajUslugu(Dusluge.VECERA);
	}

	@Test
	public void testDodajUslugu() {
		assertEquals(3, dodatneUsluge.vratiUsluge().size());
	}
	
	@Test
	public void testIzbrisiUslugu() {
		dodatneUsluge.izbrisiUslugu(Dusluge.DORUCAK);
		assertEquals(2, dodatneUsluge.vratiUsluge().size());
	}
	
	@Test
	public void testSadrziUslugu() {
		assertTrue(dodatneUsluge.sadrziUslugu(Dusluge.DORUCAK));
	}
	
	@Test
	public void testClearAll() {
		dodatneUsluge.clearAll();
		assertEquals(0, dodatneUsluge.vratiUsluge().size());
	}
	
	@Test
	public void testSetCharacteristic() {
		dodatneUsluge.clearAll();
		dodatneUsluge.dodajUslugu(Dusluge.DORUCAK);
		dodatneUsluge.dodajUslugu(Dusluge.RUCAK);
		dodatneUsluge.dodajUslugu(Dusluge.VECERA);
		assertEquals(3, dodatneUsluge.vratiUsluge().size());
	}
	
	@AfterEach
	public void ocisti() {
		dodatneUsluge.clearAll();
	}

}
