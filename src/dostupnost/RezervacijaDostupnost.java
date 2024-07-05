package dostupnost;

import java.util.ArrayList;
import java.util.HashSet;

import entiteti.Osoba;
import entiteti.Rezervacija;
import entiteti.Soba;
import enumi.Dusluge;
import enumi.Status;
import enumi.TipSobe;
import projekat.Cjenovnici;
import projekat.OsobeDostupnost;
import projekat.Rezervacije;

public class RezervacijaDostupnost {
	
	//make it into a singleton
	private static RezervacijaDostupnost instance = null;
	
	private RezervacijaDostupnost() {

	}
	
	public static RezervacijaDostupnost getInstance() {
		if (instance == null) {
			instance = new RezervacijaDostupnost();
		}
		return instance;
	}
	
	//uzme objekat Rezervacija, nadje koji je najveci prisutan ID medju svim ostalima rezervacijama, i vrati taj ID + 1
	public int vratiID() {
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		int maxID = 0;
		for (Rezervacija rez : sveRezervacije) {
			if (rez.getID() > maxID) {
				maxID = rez.getID();
			}
		}
		return maxID + 1;
	}
	
	public Object[][] vratiSveRezervacijeZaTablu() {
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		ArrayList<Rezervacija> rezervacijeOsobe = new ArrayList<Rezervacija>();
		rezervacijeOsobe = sveRezervacije;

		Object[][] rezervacije = new Object[rezervacijeOsobe.size()][9];
		for (int i = 0; i < rezervacijeOsobe.size(); i++) {
			rezervacije[i][0] = rezervacijeOsobe.get(i).getKorisnickoIme();
			rezervacije[i][1] = rezervacijeOsobe.get(i).getDatumPocetka();
			rezervacije[i][2] = rezervacijeOsobe.get(i).getDatumKraja();
			rezervacije[i][3] = rezervacijeOsobe.get(i).getTip();
			rezervacije[i][4] = OsobeDostupnost.getInstance().vratiImenaUsluga(rezervacijeOsobe.get(i).getUsluge()); //trebam da dodam i u REZERVACIJE obo getusluge
			rezervacije[i][5] = rezervacijeOsobe.get(i).getCijena();
			rezervacije[i][6] = rezervacijeOsobe.get(i).getStatus();
			rezervacije[i][7] = rezervacijeOsobe.get(i).getID();
			
			Soba soba = rezervacijeOsobe.get(i).getSoba();
			if (soba == null) {
				rezervacije[i][8] = "Nema sobe";
			} else {
				rezervacije[i][8] = soba.getID();
			}
			
			
			
		}

		return rezervacije;
	}
	
	//ZA DODAVANJE JEDNE FUNKCIJA
	
	
	public boolean isPossible(String korisnickoIme, String pocetak, String kraj, TipSobe tip, String usluge) {
		Dostupnost dostupnost = Dostupnost.getInstance();
		if(!dostupnost.isDate(pocetak) || !dostupnost.isDate(kraj) || tip == null || usluge == null || korisnickoIme.equals("") || korisnickoIme == null) {
			return false;
		}
		return true;
		
	}
	
	public boolean napraviRezervaciju(String korisnickoIme, String pocetak, String kraj, TipSobe tip, String usluge) {
		Dostupnost dostupnost = Dostupnost.getInstance();
        
		if(!isPossible(korisnickoIme, pocetak, kraj, tip, usluge)) {
			return false;
		}
		
		int[] pocetakDate = dostupnost.stringUDatum(pocetak);
		int[] krajDate = dostupnost.stringUDatum(kraj);
		ArrayList<Dusluge> uslugeList = dostupnost.stringUDusluge(usluge);
		
		Rezervacija rez = new Rezervacija(Status.NA_CEKANJU, pocetakDate[0], pocetakDate[1], pocetakDate[2], krajDate[0], krajDate[1], krajDate[2], tip, korisnickoIme);
		for (Dusluge usluga : uslugeList) {
			rez.addUsluge(usluga);
		}
		Rezervacije.getInstance().addRezervacije(rez);
		return true;
	}
	
	
	
	public boolean napraviRezervaciju(String korisnickoIme, String pocetak, String kraj, TipSobe tip, String usluge, Status status) {
		Dostupnost dostupnost = Dostupnost.getInstance();
        
		if(!isPossible(korisnickoIme, pocetak, kraj, tip, usluge)) {
			return false;
		}
		
		int[] pocetakDate = dostupnost.stringUDatum(pocetak);
		int[] krajDate = dostupnost.stringUDatum(kraj);
		ArrayList<Dusluge> uslugeList = dostupnost.stringUDusluge(usluge);
		
		Rezervacija rez = new Rezervacija(Status.NA_CEKANJU, pocetakDate[0], pocetakDate[1], pocetakDate[2], krajDate[0], krajDate[1], krajDate[2], tip, korisnickoIme);
		for (Dusluge usluga : uslugeList) {
			rez.addUsluge(usluga);
		}
		
		rez.setStatus(status);
		
		Rezervacije.getInstance().addRezervacije(rez);
		return true;
	}
	
	
	
	public boolean editujRezervaciju(int ID, String korisnickoIme, String pocetak, String kraj, TipSobe tip,
			String usluge) {
		Dostupnost dostupnost = Dostupnost.getInstance();

		if (!isPossible(korisnickoIme, pocetak, kraj, tip, usluge)) {
			return false;
		}

		int[] pocetakDate = dostupnost.stringUDatum(pocetak);
		int[] krajDate = dostupnost.stringUDatum(kraj);
		ArrayList<Dusluge> uslugeList = dostupnost.stringUDusluge(usluge);
		
		//ekstra da bi ostao status
		
		Rezervacija stara = Rezervacije.getInstance().vratiPoID(ID);
		Status status = stara.getStatus();
		
		//jasno

		Rezervacije.getInstance().potpunoAnulirajRezervaciju(ID);
		
		
		
		return napraviRezervaciju(korisnickoIme, pocetak, kraj, tip, usluge, status);
	}
	
	// POMOCNE
	
	public String DuslugaUString(Dusluge dusluga) {
		if (dusluga == Dusluge.DORUCAK) {
            return "DORUCAK";
        } else if (dusluga == Dusluge.RUCAK) {
            return "RUCAK";
        } else if (dusluga == Dusluge.VECERA) {
            return "VECERA";
        } else if (dusluga == Dusluge.BAZEN) {
            return "BAZEN";
        } else if (dusluga == Dusluge.SPA_CENTAR) {
            return "SPA_CENTAR";
        } else {
            return null;
        }
    
	}
	
	public String DuslugeUString(ArrayList<Dusluge> dusluge) {
		String line = "";
		for (Dusluge dusluga : dusluge) {
			line += DuslugaUString(dusluga) + ", ";
		}
		if (line.length() > 2) {
			line = line.substring(0, line.length() - 2);
		}
		return line;
	}
	
	
	//ODAVDE DOLJE JE SVE ZA FILTER!!!!!
	//ideja je da cu pocetnu listu svih rezervacija da provucem kroz 5 razlicitih funkcija koje vracaju listu rezervacija, na kraju
	// sa konacnom listom punim tabelu i tjt
	public ArrayList<Rezervacija> vratiIspravneRezervacije(HashSet<Dusluge> usluge, HashSet<TipSobe> tipovi, int ID, int minCijena, int MaxCijena ){
		
		//pozivam tih pet funkcija
		ArrayList<Rezervacija> sveRezervacije = Rezervacije.getInstance().vratiRezervacije();
		ArrayList<Rezervacija> ispravneRezervacije = new ArrayList<Rezervacija>();
		ispravneRezervacije = ispravneUsluge(usluge, sveRezervacije);
		ispravneRezervacije = ispravneTipovi(tipovi, ispravneRezervacije);
		ispravneRezervacije = ispravneID(ID, ispravneRezervacije);
		ispravneRezervacije = ispravneCijena(minCijena, MaxCijena, ispravneRezervacije);
		
		return ispravneRezervacije;
		
	}
	
	
	public ArrayList<Rezervacija> ispravneUsluge(HashSet<Dusluge> usluge, ArrayList<Rezervacija> sveRezervacije) {
		ArrayList<Rezervacija> ispravneRezervacije = new ArrayList<Rezervacija>();
		for (Rezervacija rez : sveRezervacije) {
			if (ispravneUslugeJedna(rez, usluge)) {
				ispravneRezervacije.add(rez);
			}
		}
		return ispravneRezervacije;
	}
	
	public boolean ispravneUslugeJedna(Rezervacija rez, HashSet<Dusluge> usluge) {
		//make it so that the function returns true if the reservation has all the services from the set
		if (usluge == null) {
			if (rez.getUsluge().isEmpty()) {
                return true;
			} else {
				return false;
			}
			
		}
		
		if (rez.getUsluge().containsAll(usluge)) {
			return true;
		} else {
			return false;
		}
		
	}
	

	
	public ArrayList<Rezervacija> ispravneTipovi(HashSet<TipSobe> tipovi, ArrayList<Rezervacija> sveRezervacije) {
		ArrayList<Rezervacija> ispravneRezervacije = new ArrayList<Rezervacija>();
		for (Rezervacija rez : sveRezervacije) {
			if (tipovi.contains(rez.getTip()) || tipovi.isEmpty()) {
				ispravneRezervacije.add(rez);
			}
		}
		return ispravneRezervacije;
	}
	
	public ArrayList<Rezervacija> ispravneID(int ID, ArrayList<Rezervacija> sveRezervacije) {
		ArrayList<Rezervacija> ispravneRezervacije = new ArrayList<Rezervacija>();
		for (Rezervacija rez : sveRezervacije) {
			
			if (rez.getSoba() == null && ID != -1) {
				continue;
			}
			
			if (ID == -1 || rez.getSoba().getID() == ID) {
				ispravneRezervacije.add(rez);
			}
		}
		return ispravneRezervacije;
	}
	
	public ArrayList<Rezervacija> ispravneCijena(int minCijena, int maxCijena, ArrayList<Rezervacija> sveRezervacije) {
		ArrayList<Rezervacija> ispravneRezervacije = new ArrayList<Rezervacija>();
		for (Rezervacija rez : sveRezervacije) {
			if ((rez.getCijena() >= minCijena && rez.getCijena() <= maxCijena) || (minCijena == 0 && maxCijena == 0)) {
				ispravneRezervacije.add(rez);
			}
		}
		return ispravneRezervacije;
	}


	public Object[][] vratiSveRezervacijeZaTabluFiltrirane(ArrayList<Rezervacija> ispravneRezervacije) {
		ArrayList<Rezervacija> rezervacijeOsobe = new ArrayList<Rezervacija>();
		rezervacijeOsobe = ispravneRezervacije;

		Object[][] rezervacije = new Object[rezervacijeOsobe.size()][9];
		for (int i = 0; i < rezervacijeOsobe.size(); i++) {
			rezervacije[i][0] = rezervacijeOsobe.get(i).getKorisnickoIme();
			rezervacije[i][1] = rezervacijeOsobe.get(i).getDatumPocetka();
			rezervacije[i][2] = rezervacijeOsobe.get(i).getDatumKraja();
			rezervacije[i][3] = rezervacijeOsobe.get(i).getTip();
			rezervacije[i][4] = OsobeDostupnost.getInstance().vratiImenaUsluga(rezervacijeOsobe.get(i).getUsluge()); //trebam da dodam i u REZERVACIJE obo getusluge
			rezervacije[i][5] = rezervacijeOsobe.get(i).getCijena();
			rezervacije[i][6] = rezervacijeOsobe.get(i).getStatus();
			rezervacije[i][7] = rezervacijeOsobe.get(i).getID();
			
			Soba soba = rezervacijeOsobe.get(i).getSoba();
			if (soba == null) {
				rezervacije[i][8] = "Nema sobe";
			} else {
				rezervacije[i][8] = soba.getID();
			}
			
			
			
		}

		return rezervacije;
	}

	
	public Object[][] vratiSveRezervacijeZaTabluFiltrirane(HashSet<Dusluge> usluge, HashSet<TipSobe> tipovi, int ID,
			int minCijena, int MaxCijena) {
		ArrayList<Rezervacija> ispravneRezervacije = vratiIspravneRezervacije(usluge, tipovi, ID, minCijena, MaxCijena);
		return vratiSveRezervacijeZaTabluFiltrirane(ispravneRezervacije);
	}
	
	
	
	
}







