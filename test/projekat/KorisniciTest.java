package projekat;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import enumi.Pol;
import enumi.VrstaKorisnika;

class KorisniciTest {
	
	private Korisnici korisnici;
	
	@BeforeEach
	public void setUp() {
		korisnici = Korisnici.getInstance();
		LocalDate datum2 = LocalDate.of(1970, 1, 1);
		
		korisnici.dodajKorisnika("Pera", "Peric", Pol.MUSKO, datum2 , "+382", "BUlevar", "Perica123", "1234567");
	}

	@Test
	public void testDodajKorisnika() {
		LocalDate datum = LocalDate.now();
		
		LocalDate datum2 = LocalDate.of(1970, 1, 1);
		
		
		assertEquals(1, korisnici.vratiOsobe().size());
	}
	
	@Test
	public void testUkloniOsobuPoImenu() {
		korisnici.ukloniOsobu("Perica123");
		assertEquals(0, korisnici.vratiOsobe().size());
	}
	
	@Test
	public void testKorisnickoImeZauzeto() {
		assertTrue(korisnici.korisnickoImeZauzeto("Perica123"));
	}
	
	@Test
	public void testDodajKorisnikaOnemoguceno() {
		LocalDate datum = LocalDate.now();
		
		LocalDate datum2 = LocalDate.of(1970, 1, 1);

		korisnici.dodajKorisnika("Pera", "Peric", Pol.MUSKO, datum2, "+382", "BUlevar", "Perica123", "1234567");
		assertEquals(1, korisnici.vratiOsobe().size());
	}
	
	@Test
	public void testDodajRadnika() {
		LocalDate datum = LocalDate.now();
		
		LocalDate datum2 = LocalDate.of(1970, 1, 1);

		korisnici.dodajRadnika("Pera", "Peric", Pol.MUSKO, datum2, "+382", "BUlevar", "Perica1234", "1234567", "faks", 10, 150000, VrstaKorisnika.RECEPCIONER );
		assertEquals(2, korisnici.vratiOsobe().size());
	}
	
	@Test
	public void testDodajRadnikaOnemoguceno() {
		LocalDate datum = LocalDate.now();
		
		LocalDate datum2 = LocalDate.of(1970, 1, 1);

		korisnici.dodajRadnika("Pera", "Peric", Pol.MUSKO, datum2, "+382", "BUlevar", "Perica123", "1234567", "faks",
				10, 150000, VrstaKorisnika.RECEPCIONER);
		assertEquals(1, korisnici.vratiOsobe().size());
	}
	
	
	
	
	@AfterEach
	public void ocisti() {
		korisnici.clearAll();
	}

}
