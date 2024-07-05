package projekat;

import java.util.ArrayList;

import entiteti.Osoba;
import entiteti.Rezervacija;
import enumi.Dusluge;


public class OsobeDostupnost {

	private static OsobeDostupnost instance = new OsobeDostupnost();
	
	private OsobeDostupnost() {

	}
	
	public static OsobeDostupnost getInstance() {
		if (instance == null) {
			instance = new OsobeDostupnost();
		}
		return instance;
	}
	
	
	//vrati Osoba na osnovu korisnickoIme
	public Osoba vratiOsobu(String korisnickoIme) {
		ArrayList<Osoba> sveOsobe = Korisnici.getInstance().vratiOsobe();

		for (Osoba osoba : sveOsobe) {
			if (osoba.getKorisnickoIme().equals(korisnickoIme)) {
				return osoba;
			}
		}

		return null;
	}
	
	// dio za dostupnost
	public Object[][] vratiRezervacijeZaTablu(Osoba osoba) {
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		ArrayList<Rezervacija> rezervacijeOsobe = new ArrayList<Rezervacija>();
		for (Rezervacija rezervacija : sveRezervacije) {
			if (rezervacija.getKorisnickoIme().equals(osoba.getKorisnickoIme())) {
				rezervacijeOsobe.add(rezervacija);
			}
		}

		Object[][] rezervacije = new Object[rezervacijeOsobe.size()][7];
		for (int i = 0; i < rezervacijeOsobe.size(); i++) {
			rezervacije[i][0] = rezervacijeOsobe.get(i).getDatumPocetka();
			rezervacije[i][1] = rezervacijeOsobe.get(i).getDatumKraja();
			rezervacije[i][2] = rezervacijeOsobe.get(i).getTip();
			rezervacije[i][3] = vratiImenaUsluga(rezervacijeOsobe.get(i).getUsluge()); //trebam da dodam i u REZERVACIJE obo getusluge
			rezervacije[i][4] = rezervacijeOsobe.get(i).getCijena();
			rezervacije[i][5] = rezervacijeOsobe.get(i).getStatus();
			rezervacije[i][6] = rezervacijeOsobe.get(i).getID();
			
		}

		return rezervacije;
	}
	
	//priva listu Dusluga, vraca string[] sa imenima usluga
	public String vratiImenaUsluga(ArrayList<Dusluge> usluge) {
		String imenaUsluga = "";
		
		if(usluge == null) {
			return "";
		}
		
		for (int i = 0; i < usluge.size(); i++) {
			System.out.println(usluge.size());
			System.out.println(usluge.get(i));
			imenaUsluga = imenaUsluga + ", " +  usluge.get(i).toString();
		}
		
		if (imenaUsluga.length() == 0) {
			return "";
		}
		imenaUsluga = imenaUsluga.substring(2);
		return imenaUsluga;
	}
	

}
