package dostupnost;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import enumi.Pol;
import enumi.VrstaKorisnika;
import projekat.Korisnici;

class DostupnostTest {
	
	private Dostupnost dostupnost;
	private Korisnici korisnici;

	@BeforeEach
	public void setUp() {
		 dostupnost = Dostupnost.getInstance();
		 korisnici = Korisnici.getInstance();
		LocalDate datum2 = LocalDate.of(1970, 1, 1);
		
		korisnici.dodajKorisnika("Pera", "Peric", Pol.MUSKO, datum2 , "+382", "BUlevar", "Perica123", "1234567");
	}
	
	@Test
	public void testDetermineLoginFalse() {
		assertEquals(null, dostupnost.determineLogin("Pera", "Peric"));
	
	}
	
	@Test
	public void testDetermineLoginTrue() {
		assertEquals(korisnici.getOsoba("Perica123"), dostupnost.determineLogin("Perica123", "1234567"));
	}
	
	@Test
	public void testLoginFalse() {
		assertFalse(dostupnost.login("Pera"));
	}
	
	@Test
	public void testLoginTrue() {
		dostupnost.determineLogin("Perica123", "1234567");
		assertTrue(dostupnost.login("Perica123"));
	}
	
	@Test
	public void testVrstaKorisnika() {
		dostupnost.determineLogin("Perica123", "1234567");
		System.out.println(Dostupnost.currentLoginLevel());
		System.out.println(VrstaKorisnika.GOST);
		assertEquals(VrstaKorisnika.GOST, Dostupnost.currentLoginLevel());
	}
	
	@Test
	public void testIsAdmin() {
		dostupnost.determineLogin("Perica123", "1234567");
		assertFalse(Dostupnost.isAdmin());
	}
	
	
	
	
	
	
	
	@AfterEach
	public void ocisti() {
		korisnici.clearAll();
		Dostupnost.getInstance().clearAll();
	}

}
