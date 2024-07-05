package izvjestajiLogika;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import entiteti.Osoba;
import entiteti.Radnik;
import entiteti.Rezervacija;
import projekat.Korisnici;
import projekat.Rezervacije;
import enumi.Status;
import enumi.VrstaKorisnika;

public class RezervacijeDinamcki {
	
	private ArrayList<Rezervacija> rezervacije =  new ArrayList<Rezervacija>();
	
	private static RezervacijeDinamcki instance;
	private int potvrdjeno = 0;
	private int otkazano = 0;
	private int odbijeno = 0;
	
	private int prihod = 0;
	private int rashod = 0;
	private int netoPrihod = 0;
	
	private int ukupnoRezervacija = 0;
	private int ukupnoObradjenih = 0;
	private int ukupnoNeobradjenih = 0;
	
	
	private RezervacijeDinamcki() {

	}
	
	
	public static RezervacijeDinamcki getInstance() {
		if (instance == null) {
			instance = new RezervacijeDinamcki();
		}
		return instance;
	}
	
	
	//odredi sve rezervacije prihvatljive, alo tako da se nalaze u opsegu datuma
	public void odrediRezervacije(ArrayList<Rezervacija> sveRezervacije, LocalDate datumOd, LocalDate datumDo) {
		
		sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		
		for (Rezervacija rezervacija : sveRezervacije) {
			if (rezervacija.getDatumPocetka().compareTo(datumOd) >= 0
					&& rezervacija.getDatumKraja().compareTo(datumDo) <= 0) {
				rezervacije.add(rezervacija);
			}
		}
	}
	
	
	public void updateData() {
		resetAll();
		
        
        for (Rezervacija rezervacija : rezervacije) {
        	ukupnoRezervacija++;
            if (rezervacija.getStatus() == Status.POTVRDJENA) {
                potvrdjeno++;
                ukupnoObradjenih++;
                
                prihod += rezervacija.getCijena();
            } else if (rezervacija.getStatus() == Status.OTKAZANA) {
                otkazano++;
                ukupnoObradjenih++;
                
			} else if (rezervacija.getStatus() == Status.ODBIJENA) {
				odbijeno++;
				ukupnoObradjenih++;
				
			}else {ukupnoNeobradjenih++;}
        }
        
        netoPrihod = prihod - rashod;
        
    }
	
	public void updateDataRashod(LocalDate datumOd, LocalDate datumDo) {
		
		ArrayList<Osoba> osobe = Korisnici.getInstance().vratiOsobe();
		for (Osoba osoba : osobe) {
			System.out.println(osoba.getVrsta());
			if (osoba.getVrsta() != VrstaKorisnika.GOST) {
				System.out.println("Nije gost");
				rashod += ((Radnik) osoba).getPlata();
			}
		}
		
		//pomnozi rashod za razlikom mjeseci datuma
		int razlikaGodina = datumDo.getYear() - datumOd.getYear();
		int razlikaMjeseci = razlikaGodina * 12 + datumDo.getMonthValue() - datumOd.getMonthValue();
		
		rashod *= razlikaMjeseci;
		
		
	}
	
	public void updateAll(String datumOd, String datumDo) {
		rezervacije.clear(); //mora da se ne bi duplirali podaci
		rashod = 0; // mora da se ne bi duplirali podaci
		odrediRezervacije(rezervacije, LocalDate.parse(datumOd), LocalDate.parse(datumDo));
		
		updateDataRashod(LocalDate.parse(datumOd), LocalDate.parse(datumDo));
		updateData();
	}
	
	
	private void resetAll()
	{
		potvrdjeno = 0;
        otkazano = 0;
        odbijeno = 0;
        prihod = 0;
        //rashod = 0;  #jer izracuna prije poziva ove funkcije jbg
        netoPrihod = 0;
        ukupnoRezervacija = 0;
        ukupnoObradjenih = 0;
        ukupnoNeobradjenih = 0;
        
    
	}
	
	public int getPotvrdjeno() {
		return potvrdjeno;
	}
	
	public int getOtkazano() {
		return otkazano;
	}
	
	public int getOdbijeno() {
		return odbijeno;
	}
	
	public int getPrihod() {
		return prihod;
	}
	
	public int getRashod() {
		return rashod;
	}
	
	public int getNetoPrihod() {
		return netoPrihod;
	}
	
	public int getUkupnoRezervacija() {
		return ukupnoRezervacija;
	}
	
	public int getUkupnoObradjenih() {
		return ukupnoObradjenih;
	}
	
	public int getUkupnoNeobradjenih() {
		return ukupnoNeobradjenih;
	}
	
	
	//ZA PIECHART
	public LinkedHashMap<Status, Integer> vratiPiechart(){
		LinkedHashMap<Status, Integer> podaci = new LinkedHashMap<>();
		for (Status status : Status.values()) {
			podaci.put(status, 0);
		}
		
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		for (Rezervacija rezervacija : sveRezervacije) {
			if (rezervacija.getDatumKreacije().compareTo(LocalDate.now().minusMonths(1)) >= 0) {
				podaci.put(rezervacija.getStatus(), podaci.get(rezervacija.getStatus()) + 1);
			}
		}
		
		return podaci;
		
	}
	
}
