package projekat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

import entiteti.Rezervacija;
import entiteti.Soba;
import enumi.Status;
import enumi.TipSobe;

public class DostupnostDinamicna {
	
	private static DostupnostDinamicna instance = new DostupnostDinamicna();
	
	

	private DostupnostDinamicna() {

	}

	public static DostupnostDinamicna getInstance() {
		if (instance == null) {
			instance = new DostupnostDinamicna();
		}
		return instance;
	}
	
	
	// funkcija koja vraca sve datume u kojima je soba zauzeta
	public LinkedHashMap<LocalDate,LocalDate> getSkupDatuma(Soba soba){
		LinkedHashMap<LocalDate,LocalDate> skupeDatuma = new LinkedHashMap<LocalDate,LocalDate>();
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		
		for (Rezervacija rezervacija : sveRezervacije) {
			if (rezervacija.getSoba()!= null &&  rezervacija.getSoba().getID() == soba.getID()) {
				//Interesantan bug, nisam jednacio po ID, nego samo po samom objektu
				//uz pomoc equals, i vracao je jednako za sobe istog tipa, sem ako su u drugacijem stanju???????
				skupeDatuma.put(rezervacija.getDatumPocetka(), rezervacija.getDatumKraja());
			}
		}
		
		return skupeDatuma;
		
	}
	
	// funkcija koja na provjerava da li je soba slobodna u zadatom periodu
	public boolean sobaSlobodna(Soba soba, LocalDate datumPocetka, LocalDate datumKraja) {
		LinkedHashMap<LocalDate, LocalDate> skupeDatuma = getSkupDatuma(soba);

		for (LocalDate pocetak : skupeDatuma.keySet()) {
			LocalDate kraj = skupeDatuma.get(pocetak);
			System.out.println("Pocetak: " + pocetak + " Kraj: " + kraj);
			if (!(datumPocetka.compareTo(kraj) >= 0 || datumKraja.compareTo(pocetak) <= 0)) {
				return false;
			}
		}

		return true;
	}
	
	// funkcija koja na osnovu tipa Sobe i datuma vraca prvu odgovarajucu
	public Soba vratiSlobodnuSobu(TipSobe tip, LocalDate datumPocetka, LocalDate datumKraja) {
		ArrayList<Soba> sobe = Sobe.getInstance().vratiListu();
		for (Soba soba : sobe) {
			if (soba.getVrsta().equals(tip)) {
				System.out.println("Soba koja je prihvatljiv kandidat ID: " + soba.getID());
				
				if(sobaSlobodna(soba, datumPocetka, datumKraja)) { return soba;}
				
				
			}
		}
		return null;
	}
	
	// funkcija koja prikazuje sve slobodne tipove soba u zadatom periodu
	public void prikaziSlobodneSobe(LocalDate datumPocetka, LocalDate datumKraja) {
		ArrayList<Soba> sobe = Sobe.getInstance().vratiListu();
		HashSet<TipSobe> dostupniTipovi = new HashSet<TipSobe>();
		for (Soba soba : sobe) {
			if (sobaSlobodna(soba, datumPocetka, datumKraja)) {
				dostupniTipovi.add(soba.getVrsta());
			}
		}
		
		System.out.println("****************DOSTUPNE SOBE****************");
		for (TipSobe tip : dostupniTipovi) {
			System.out.println(tip);
		}
		System.out.println("**********************************************");
	}
	
	
	// wrapper za prikaziSlobodneSobe
	public void datumskaDostupnost(int yearP, int monthP, int dayP, int yearK, int monthK, int dayK) {
		LocalDate datumPocetka = LocalDate.of(yearP, monthP, dayP);
		LocalDate datumKraja = LocalDate.of(yearK, monthK, dayK);
		prikaziSlobodneSobe(datumPocetka, datumKraja);
	}

	public void otkaziSveStareRezervacije() {
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		LocalDate danas = LocalDate.now();
		for (Rezervacija rezervacija : sveRezervacije) {
			if (rezervacija.getDatumKraja().compareTo(danas) < 0) {
				rezervacija.setStatus(Status.ODBIJENA);
			}
		}
	}
	
}
