package projekat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import entiteti.*;
import enumi.*;

public class DostupnostPrvi {
	
	private Sobe sobePravi;
	private Rezervacije rezervacijePrave;
	private LinkedHashMap<Soba, ArrayList<Rezervacija>> dostupnost = new LinkedHashMap<Soba, ArrayList<Rezervacija>>();
	
	public DostupnostPrvi(Rezervacije rezervacije, Sobe sobe) {
		this.rezervacijePrave = rezervacije;
		this.sobePravi = sobe;
	}
	
	
	private boolean kompatibilnost (Rezervacija trenutnaRezervacija, ArrayList<Rezervacija> sobneRezervacije) {
		boolean kompatiblno = true;
		for( Rezervacija sobnaRezervacija: sobneRezervacije) {
			LocalDate trenutnaRezervacijaP = trenutnaRezervacija.getDatumPocetka();
			LocalDate trenutnaRezervacijaK = trenutnaRezervacija.getDatumKraja();
			LocalDate sobnaRezervacijaP = sobnaRezervacija.getDatumPocetka();
			LocalDate sobnaRezervacijaK = sobnaRezervacija.getDatumKraja();
			
			if(!(trenutnaRezervacijaP.compareTo(sobnaRezervacijaK) == 1 || trenutnaRezervacijaK.compareTo(sobnaRezervacijaP) == -1)) {
				
				kompatiblno = false;
				
			}
		}
		
		return kompatiblno;
	}
	
	
	private void stvoriKopiju(ArrayList<Rezervacija> kopija, ArrayList<Rezervacija> zaKopirati) {
		
		for(Rezervacija rezervacija: rezervacijePrave.vratiRezervacije()) {
					kopija.add(rezervacija); 
		}
	}
	
	
	public void updateAll() {
		ArrayList<Rezervacija> kopijaRezervacija = rezervacijePrave.vratiRezervacije(); 
		kopijaRezervacija = new ArrayList<Rezervacija>();
		stvoriKopiju(kopijaRezervacija, rezervacijePrave.vratiRezervacije()); 
		
		for(Soba soba: sobePravi.vratiListu()) {
			dostupnost.put(soba, new ArrayList<Rezervacija>()); 
		}
		
		for(Rezervacija rezervacija: kopijaRezervacija)
		 {
			
			
			
			for(Entry<Soba, ArrayList<Rezervacija>> entry: dostupnost.entrySet()) {
				Soba trenutnaSoba = entry.getKey();
				
				if(trenutnaSoba.getVrsta() == rezervacija.getTip() ) {
					/* kad su tipovi jednaki, treba provjeriti datume sve !!!rezervacije!!! */
		
					if (kompatibilnost(rezervacija, entry.getValue())) {
						entry.getValue().add(rezervacija);
						 /* ovo bi trebalo skinuti sa ove liste, ali ne one druge*/
						
						rezervacija.setStatus(Status.POTVRDJENA);
						// System.out.println("Upravo je prikacenu za sobu");
						break;
						
						
						
						
					}
				}
				
			}
			
			
		}
		
		
	}
	
	
	public void datumskaDostupnost(int yearP, int monthP, int dayP, int yearK, int monthK, int dayK) {
		
		
		LinkedHashSet<TipSobe> slobodniTipovi = new LinkedHashSet<TipSobe>();
		Rezervacija testna = new Rezervacija( Status.NA_CEKANJU, yearP, monthK, dayP, yearK, monthK, dayK,TipSobe.DVOKREVETNA , "samo test");
		
		for(Entry<Soba, ArrayList<Rezervacija>> entry: dostupnost.entrySet()) {
			
			if(kompatibilnost(testna, entry.getValue())) {
				slobodniTipovi.add(entry.getKey().getVrsta());
				// System.out.println("proslo");
			}
			
		}
		
		
		System.out.println("****************DOSTUPNE SOBE****************");
		for(TipSobe prisutanTip: slobodniTipovi) {
			System.out.println(prisutanTip);
		}
		System.out.println("**********************************************");
		
		
		
		
		
		
	}
	

}
