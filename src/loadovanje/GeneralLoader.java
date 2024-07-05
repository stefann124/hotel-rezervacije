package loadovanje;

import projekat.Cjenovnici;
import projekat.Korisnici;
import projekat.Rezervacije;
import projekat.Sobe;

public class GeneralLoader {
	// glavna metoda za loadovanje, i glavna metoda za pisanje
	
	public static void writeAll() {
		LoadovanjeUsluga.getInstance().writeUsluge();
		LoadRezervacija.writeRezervacije();
		LoadovanjeDana.writeSobe();
		LoadovanjeKorisnika.writeOsobe();
		LoadovanjeCijenovnika.writeCijenovnici();
		LoadovanjeDana.writeSpremanja();
		
	}
	
	public static void loadAll() {
		clearAll();
		// prije loadovanja sve mora biti ocisceno i iz dinamicne memore
		LoadovanjeUsluga.getInstance().loadUsluge();
		LoadovanjeDana.loadSobe();
		LoadovanjeCijenovnika.loadCijenovnici();
		
		// prvo osobe, jer se rezervaacije nadovezuju na osobe, i ako se dobro sjecam autmatski ih updateuju
		LoadovanjeKorisnika.loadOsobe();
		LoadRezervacija.loadRezervacije();
		LoadovanjeDana.loadSpremanja();
		
		
	}
	
	private static void clearAll() {
		//ocisti sve koristeci clearAll
		Sobe.getInstance().clearAll();
		Cjenovnici.getInstance().clearAll();
		Korisnici.getInstance().clearAll();
		Rezervacije.getInstance().clearAll();
	}

}
