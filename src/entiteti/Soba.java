package entiteti;
import java.util.HashSet;

import dostupnost.SobaricaDostupnost;
import enumi.*;
import izvjestajiLogika.SobariceIzvjestaji;
import projekat.Korisnici;
import projekat.Rezervacije;



public class Soba {
	
	private Zauzetost stanje = Zauzetost.SLOBODNA;
	private TipSobe vrsta = TipSobe.JEDNOKREVETNA;
	private int id = 0;
	private HashSet<OsobinaSobe> osobine = new HashSet<OsobinaSobe>();
	
	
	public Soba() {
		
	}
	
	public Soba(TipSobe vrsta) {
		this.vrsta = vrsta;
	}
	
	public Soba(TipSobe vrsta, Zauzetost stanje) {
		this.vrsta = vrsta;
		setStanje(stanje);
	}
	
	public Zauzetost getStanje() {
		return stanje;
	}
	public void setStanje(Zauzetost stanje) {
		this.stanje = stanje;
		if (stanje == Zauzetost.SPREMANJE) { //presko iz zuzet u spremanje
			SobaricaDostupnost.getInstance().dodajSobu(this);
		} else if (stanje == Zauzetost.SLOBODNA) { // presla iz spremanje u slobodna
			SobaricaDostupnost.getInstance().ukloniSobuSaSobarice(this);//nadam se da ovo ne bi imalo problema ko ono?? ne bi trebalo
			//znaci ociscena je, to treba nekoj sobarici da se doda
			SobariceIzvjestaji.getInstance().sobaOciscena();
		}
		
	}
	public TipSobe getVrsta() {
		return vrsta;
	}
	public void setVrsta(TipSobe vrsta) {
		this.vrsta = vrsta;
	}
	
	public int getID() {
		return id;
	}
	
	public void setID(int id) {
		this.id = id;
	}
	
	public boolean equals(Object obj) {
		if(!(obj instanceof Soba)) {
			return false;
		}
		
		Soba dataSoba = (Soba) obj;
		
		if( dataSoba.getStanje() == this.stanje && dataSoba.getVrsta() == this.vrsta) {
			return true;
			
		} else {
			return false;
		}
	}
	
	public boolean equalsVrsta(Object obj) {
		if(!(obj instanceof Soba)) {
			return false;
		}
		
		Soba dataSoba = (Soba) obj;
		
		if(dataSoba.getVrsta() == this.vrsta) {
			return true;
			
		} else {
			return false;
		}
	}
	
	//SEKCIJA ZA UKLANJANJE SA ADEKVATNIH STVARI
	
	public void pripremiZaUklananje() {
		makniSaSobarice();
		makniSaRezervacija();
	}
	
	public void makniSaSobarice() {
		for (Osoba osoba : Korisnici.getInstance().vratiOsobe()) {
			if (osoba instanceof Sobarica) {
				Sobarica s = (Sobarica) osoba;
				if (s.getSobe().contains(this)) {
					s.removeSoba(this);
				}
			}
		}
	}
	
	public void makniSaRezervacija() {
		for (Rezervacija rezervacija : Rezervacije.getInstance().vratiRezervacije()) {
			if (rezervacija.getSoba() != null && rezervacija.getSoba().equals(this)) {
				rezervacija.setStatus(Status.NA_CEKANJU); //ovo automatski stavi na null
				
			}
		}
	}

	public HashSet<OsobinaSobe> getOsobine() {
		return osobine;
	}

	public void setOsobine(HashSet<OsobinaSobe> osobine) {
		this.osobine = osobine;
	}
	
	public void addOsobina(OsobinaSobe osobina) {
		this.osobine.add(osobina);
	}
	
}
