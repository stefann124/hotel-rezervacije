package projekat;
import java.time.LocalDate;
import entiteti.*;
import enumi.*;
import view.AdminFrame;
import view.GuestFrame;
import view.LoginDialog;
import view.MainFrame;
import view.RecepcionerFrame;
import view.SobaricaFrame;

import java.time.format.DateTimeFormatter;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import loadovanje.GeneralLoader;
import loadovanje.LoadRezervacija;
import loadovanje.LoadovanjeCijenovnika;
import loadovanje.LoadovanjeDana;
import loadovanje.LoadovanjeKorisnika;
import loadovanje.LoadovanjeUsluga;
import dostupnost.Dostupnost;

public class Projekat {
	
	public static void test1()  {
		
		Korisnici korisnici = Korisnici.getInstance();
		korisnici.dodajRadnika("Pera", "Peric",Pol.MUSKO, LocalDate.of(1994, 1, 1), "+381", "test@email", "Perica", "perica123", "Faks",
				15,880000, VrstaKorisnika.ADMINISTRATOR);
		
		korisnici.dodajRadnika("Pera", "Peric",Pol.MUSKO, LocalDate.of(1994, 1, 1), "+381", "test@email", "a", "a", "Faks",
				15,880000, VrstaKorisnika.ADMINISTRATOR);
		
		korisnici.dodajRadnika("Mika", "Mikic",Pol.MUSKO, LocalDate.of(1993, 6, 3), "+381", "test@email", "Mika", "abc1234",  "Faks",
				10,780000, VrstaKorisnika.RECEPCIONER); 
		
		korisnici.dodajRadnika("Nikola", "Nikolic",Pol.MUSKO, LocalDate.of(1992, 4, 11), "+381", "test@email", "Nikola Nikolic", "abc12", "Faks",
				15,780000, VrstaKorisnika.RECEPCIONER);
		
		korisnici.dodajRadnika("Jana", "Janic",Pol.MUSKO, LocalDate.of(1991, 12, 5), "+381", "test@email", "Jana Janic", "abc1", "Faks",
				15,880000, VrstaKorisnika.SOBARICA);
		
		//korisnici.dodajRadnika("Jana", "Janic",Pol.MUSKO, LocalDate.of(1991, 12, 5), "+381", "test@email", "Jana Janic2", "abc1", "Faks",
				//15,880000, VrstaKorisnika.SOBARICA);
		
		
		korisnici.ispisSvih();
		
		korisnici.ukloniOsobu("Nikola Nikolic");
		
		
		korisnici.dodajKorisnika("Milica", "Milic", Pol.ZENSKO, LocalDate.parse("2012-01-02"), "+381", "test@email", "Milica Milic", "abc123");
		
		
		try {
			korisnici.setLozinka("Milica Milic","abc123");
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		korisnici.dodajKorisnika("Ana", "Anic", Pol.ZENSKO, LocalDate.parse("2012-01-02"), "+381", "test@email", "Ana Anic", "abc123");
		
		Sobe sobe = Sobe.getInstance();
		sobe.DodajSobu(TipSobe.JEDNOKREVETNA);
		sobe.DodajSobu(TipSobe.DVOKREVETNA11);
		sobe.DodajSobu(TipSobe.DVOKREVETNA);
		sobe.DodajSobu(TipSobe.TROKREVETNA21);
		sobe.DodajSobu(TipSobe.DVOKREVETNA);
		//sobe.PromjeniSobu(TipSobe.DVOKREVETNA, TipSobe.TROKREVETNA21);  DA BI ONAMO ISPAO ERROR

		DodatneUsluge usluge = DodatneUsluge.getInstance();
		
		usluge.dodajUslugu(Dusluge.DORUCAK);
		usluge.dodajUslugu(Dusluge.RUCAK);
		usluge.dodajUslugu(Dusluge.VECERA);
		usluge.dodajUslugu(Dusluge.BAZEN);
		usluge.dodajUslugu(Dusluge.SPA_CENTAR);
		
		usluge.izbrisiUslugu(Dusluge.SPA_CENTAR);
		
		//usluge.ispis();
		
		
		Cjenovnici cjenovnici = Cjenovnici.getInstance();
		cjenovnici.dodajCjenovnik();
		cjenovnici.setDatePocetak(0, 2024, 1, 1);
		cjenovnici.setDateKraj(0, 2024, 12, 13);
		//cjenovnici.ispisSvega();
		cjenovnici.setPrice(0, Dusluge.DORUCAK, 344);
		//cjenovnici.ispisSvega();
		
		Rezervacije rezervacije = Rezervacije.getInstance();
		DostupnostPrvi dostupnost = new DostupnostPrvi(rezervacije, sobe);
		dostupnost.updateAll();
		dostupnost.datumskaDostupnost(2024, 8, 1, 2024, 8, 31);
		//rezervacije.addRezervacije(Status.NA_CEKANJU, 2024, 8, 13, 2024, 8, 23,
				//TipSobe.TROKREVETNA21, "Milica Milic");
		//rezervacije.vratiPoIndex(0).addUsluge(Dusluge.DORUCAK);
		//rezervacije.vratiPoIndex(0).addUsluge(Dusluge.VECERA);
		
		dostupnost.updateAll();
		dostupnost.datumskaDostupnost(2024, 6, 1, 2024, 6, 30);
		rezervacije.addRezervacije(Status.NA_CEKANJU, 2024, 6, 6, 2024, 6, 12, 
				TipSobe.DVOKREVETNA11, "Ana Anic");
		dostupnost.updateAll();
		
		DostupnostDinamicna dostupnostDinamicna = DostupnostDinamicna.getInstance();
		
		dostupnostDinamicna.datumskaDostupnost(2024, 6, 1, 2024, 6, 30);
		
		rezervacije.ispisPoImenu("Milica Milic", Status.POTVRDJENA);
		
		
		//sobe.DodajSobu(TipSobe.TROKREVETNA111, Zauzetost.SPREMANJE);
		//sobe.DodajSobu(TipSobe.TROKREVETNA111, Zauzetost.SPREMANJE);
		//sobe.DodajSobu(TipSobe.TROKREVETNA111, Zauzetost.SPREMANJE);
		//sobe.DodajSobu(TipSobe.TROKREVETNA111, Zauzetost.SPREMANJE);
		
		DostupnostDinamicna.getInstance().otkaziSveStareRezervacije();
		
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
		
		
		test1();
		System.out.println("Kraj programa");
		
		//Milica Milic
		//abc123
		
		//inicijalizacija GUI prozora
		GeneralLoader.loadAll();
		JFrame dummyFrame = new JFrame();
		System.out.println("Kraj programa2");
		LoginDialog.createLoginDialog(dummyFrame);
		Dostupnost dostupnost = Dostupnost.getInstance();
		dostupnost.izaberiFrame();
		
		
		
		
		
		
		
		
		
		
		

		});
		
		
	}
	
	private void testLoadovanja() {
		
		//ovdje pocinjem testove!!!!
		
				LoadovanjeDana.getInstance().writeSobe();
				LoadovanjeDana.getInstance().loadSobe();
				System.out.println("Kraj programa3");
				
				LoadovanjeUsluga.getInstance().writeUsluge();
				LoadovanjeUsluga.getInstance().loadUsluge();
				
				DodatneUsluge.getInstance().ispis(); // RADI
				Sobe.getInstance().ispisSoba(); // RADI
				
				
				//*************** ovdje zavrsavam test za 2/5 i ZA SADA RADI SVE.!!!!
				LoadovanjeCijenovnika.getInstance().writeCijenovnici();
				LoadovanjeCijenovnika.getInstance().loadCijenovnici();
				Cjenovnici.getInstance().ispisSvega();
				//*************** ovdje zavrsavam test za 3/5 i ZA SADA RADI SVE.!!!!
				LoadovanjeKorisnika.getInstance().writeOsobe();
				LoadovanjeKorisnika.getInstance().loadOsobe();
				Korisnici.getInstance().ispisSvih();
				LoadovanjeKorisnika.getInstance().writeOsobe();
				//************* ovdje zavrsavam test za korisnike i to je 4/5 za sada radi sve!!!!
				LoadRezervacija.getInstance().writeRezervacije();
				LoadRezervacija.getInstance().loadRezervacije();
				Rezervacije.getInstance().ispisSvega();
				//************** ovdje zavrsavam test za rezervacije i to je 5/5 za sada radi sve!!!!
		
		
	}

}
