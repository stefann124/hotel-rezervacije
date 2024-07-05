package projekat;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entiteti.Cjenovnik;
import enumi.Dusluge;
import enumi.TipSobe;

class CjenovniciTest {
	
	private Cjenovnici cjenovnici;
	private Cjenovnik cjenovnik;
	
	@BeforeEach
	public void setUp() {
		cjenovnici = Cjenovnici.getInstance();
		cjenovnici.dodajCjenovnik();
	}

	@Test
	public void testDodajCjenovnik() {
		assertEquals(1, cjenovnici.vratiCjenovnike().size());
	}
	
	@Test
	public void testDodajCjenovnik2() {
		cjenovnici.dodajCjenovnik();
		assertEquals(2, cjenovnici.vratiCjenovnike().size());
	}
	
	@Test
	public void testFindByID() {
		cjenovnik = cjenovnici.vratiCjenovnike().get(0);
		assertEquals(cjenovnik, cjenovnici.findByID(0));
	}
	
	@Test
	public void removeCjenovnik() {
		cjenovnici.removeCjenovnik(0);
		assertEquals(0, cjenovnici.vratiCjenovnike().size());
	}
	
	@Test
	public void testIzracunajCijenu() {
		TipSobe tip = TipSobe.JEDNOKREVETNA;
		LocalDate datum = LocalDate.now();
		//dva dana dodaj na trenutni datum
		LocalDate datum2 = datum.plusDays(2);
		ArrayList<Dusluge> dusluge = new ArrayList<Dusluge>();
		
		System.out.println(cjenovnici.getDatePocetak(0));
		System.out.println(cjenovnici.getDateKraj(0));
		assertEquals(8800, cjenovnici.izracunajCijenu(tip, datum, datum2, dusluge));
		
	}
	
	@Test
	public void testIzracunajCijenu2() {
		TipSobe tip = TipSobe.JEDNOKREVETNA;
		LocalDate datum = LocalDate.now();
		// dva dana dodaj na trenutni datum
		LocalDate datum2 = datum.plusDays(2);
		ArrayList<Dusluge> dusluge = new ArrayList<Dusluge>();
		dusluge.add(Dusluge.DORUCAK);

		assertEquals(9300, cjenovnici.izracunajCijenu(tip, datum, datum2, dusluge));

	}
	
	@AfterEach
	public void tearDown() {
		cjenovnici.clearAll();
	}

}
