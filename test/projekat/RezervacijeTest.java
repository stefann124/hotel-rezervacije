package projekat;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entiteti.Korisnik;
import entiteti.Rezervacija;
import entiteti.Soba;
import enumi.Status;
import enumi.TipSobe;

class RezervacijeTest {
	
	@BeforeEach
	public void setUp() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.addRezervacije(Status.NA_CEKANJU,  2024, 7, 6, 2024, 7, 10, TipSobe.JEDNOKREVETNA, "Nepostojeci");
	}

	@Test
	public void testAddRezervacije() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.addRezervacije(Status.NA_CEKANJU, 2024, 7, 6, 2024, 7, 10, TipSobe.JEDNOKREVETNA, "Nepostojeci");
		assertEquals(2, rezervacije.vratiRezervacije().size());
	}
	
	@Test
	public void testIzbrisiPoID() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		System.out.println(rezervacije.vratiRezervacije().size());
		rezervacije.izbrisiPoID(1);
		System.out.println(rezervacije.vratiRezervacije().size());
		assertEquals(0, rezervacije.vratiRezervacije().size());
	}
	
	@Test
	public void testIzbrisiPoID2() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.izbrisiPoID(7); //pokusava da izbrise nepostojecu, nista se ne desi
		assertEquals(1, rezervacije.vratiRezervacije().size());
	}
	
	@Test
	public void testDodijelaOsobe() {
		Rezervacija rez = Rezervacije.getInstance().vratiRezervacije().get(0);
		assertEquals("Nepostojeci", rez.getKorisnickoIme());
	}
	
	@Test
	public void testDodijelaObjektaOsobe() {
		
		Rezervacija rez = Rezervacije.getInstance().vratiRezervacije().get(0);
		assertEquals(null, rez.getSoba());
		
	}
	
	@Test
	public void testPromijeniStatus() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		//System.out.println(rezervacije.vratiPoID(1).getStatus());
		rezervacije.promijeniStatus(1, Status.POTVRDJENA);
		//System.out.println(rezervacije.vratiPoID(1).getStatus());
		assertEquals(Status.NA_CEKANJU, rezervacije.vratiPoID(1).getStatus());
		
	}
	
	@Test
	public void vratiKorisnickoIme() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		assertEquals("Nepostojeci", rezervacije.vratiKorisnickoIme(1));
	}
	
	@Test
	public void testOcisti() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.clearAll();
		assertEquals(0, rezervacije.vratiRezervacije().size());
	
	}
	
	//Sve odavde je zbog onog suite, dakle samo po sebi ce mozda biti failure
	@Test
	public void testOsobaPostoji() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.addRezervacije(Status.NA_CEKANJU, 2024, 7, 6, 2024, 7, 10, TipSobe.JEDNOKREVETNA, "Perica123");
		
		Korisnici korisnici = Korisnici.getInstance();
		Korisnik perica = korisnici.getOsoba("Perica123");
		
		
		assertEquals(perica, rezervacije.vratiPoID(1).getOsoba());
	
	}
	
	
	@Test
	public void testUspjesnaPotvrda() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		//System.out.println("OV STO PROPADE" + rezervacije.vratiPoID(1).getStatus());
		rezervacije.promijeniStatus(1, Status.POTVRDJENA);
		//System.out.println("OV STO PROPADE" + rezervacije.vratiPoID(1).getStatus());
		
		Sobe sobe = Sobe.getInstance();
		//System.out.println("OV STO PROPADE KOLICINA SOBA" + sobe.vratiListu().size());
		
		assertEquals(Status.NA_CEKANJU, rezervacije.vratiPoID(1).getStatus());
		//zbog toga sto se lansira ne po redosledu, najbolje je praviti praviti rezervacije unutar samih testova???
	}
	
	@Test
	public void testSobaPostoji() {
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.addRezervacije(Status.NA_CEKANJU, 2024, 7, 6, 2024, 7, 10, TipSobe.JEDNOKREVETNA, "Perica123");
		Sobe sobe = Sobe.getInstance();
		sobe.DodajSobu(TipSobe.JEDNOKREVETNA);
		rezervacije.promijeniStatus(2, Status.POTVRDJENA);

		
		
		Soba soba = sobe.getByID(1);
		System.out.println("OV STO PROPADE KOLICINA SOBA2222" + sobe.vratiListu().size());

		assertEquals(soba, rezervacije.vratiPoID(1).getSoba()); 

	
	}
	
	
	@AfterEach
	public void ocisti() {
		Rezervacije.getInstance().clearAll();
		Sobe.getInstance().clearAll();
	}

}
