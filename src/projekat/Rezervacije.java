package projekat;

import java.time.LocalDate;
import entiteti.*;
import enumi.*;
import java.util.ArrayList;

import dostupnost.RezervacijaDostupnost;



public class Rezervacije {
	
	
	private static Rezervacije instance = new Rezervacije();
	private static ArrayList<Rezervacija> rezervacije = new ArrayList<Rezervacija>();
	
	private Rezervacije() {
		
	}
	
	public static Rezervacije getInstance() {
		if (instance == null) {
			instance = new Rezervacije();
		}
		return instance;
	}

	public void addRezervacije(Status status, int yearP, int monthP, int dayP, int yearK, int monthK, int dayK, TipSobe tip, String korisnickoIme) {
		
		Rezervacija rezervacija = new Rezervacija(status, yearP, monthP, dayP, yearK, monthK, dayK, tip, korisnickoIme);
		rezervacija.setID(RezervacijaDostupnost.getInstance().vratiID());
		rezervacije.add(rezervacija);
		//ako se dobro sjecam, poenta sa loadovanjem, je da se ID dodijeljuje redom i cuva redom, pa je ok dinamicki ga odredjivatei?
		// mada opasno?
		
	}
	
	//specijalna jer forsira cijenu, umjesto da se automatski racuna
	public void addSpecialRezervacija(Status status, LocalDate datumPocetka, LocalDate datumKraja, TipSobe tip, String korisnickoIme,
			ArrayList<Dusluge> usluge, Soba soba, int cijena, LocalDate datumKreacije) {
		
		Rezervacija rezervacija = new Rezervacija(status, datumPocetka, datumKraja, tip, korisnickoIme, usluge, soba, cijena);
		rezervacija.setID(RezervacijaDostupnost.getInstance().vratiID());
		rezervacija.setDatumKreacije(datumKreacije);
		rezervacije.add(rezervacija);
		
	}
	
	
	public void addRezervacije(Rezervacija rez) {
		rez.setID(RezervacijaDostupnost.getInstance().vratiID());
		rezervacije.add(rez);
	}
	
	
	
	
	
	public Rezervacija vratiPoIndex(int index) {
		return rezervacije.get(index);
	}
	
	
	
	public void ispisSvega() {
		for(Rezervacija rezervacija: rezervacije) {
			rezervacija.ispis();
			System.out.println("*************************************");
		}
	}
	
	public void ispisPoImenu(String ime) {
		ArrayList<Rezervacija> trazeneRez = new ArrayList<Rezervacija>(); 
		int uspjeh = 0;
		for(Rezervacija rezervacija: rezervacije) {
			if(rezervacija.getKorisnickoIme() == ime) {
				trazeneRez.add(rezervacija);
				uspjeh = 1;
			}
		
		}
		
		if(uspjeh == 0) {
			System.out.println("ne postoje rezervacije za tu osobu");
			return;
		}
		
		for(Rezervacija rezervacija: trazeneRez) {
			rezervacija.ispis();
			System.out.println("*************************************");
		}
		
		
		
	}
	
	
	public void ispisPoImenu(String ime, Status trazeniStatus) {
		ArrayList<Rezervacija> trazeneRez = new ArrayList<Rezervacija>(); 
		int uspjeh = 0;
		for(Rezervacija rezervacija: rezervacije) {
			if(rezervacija.getKorisnickoIme() == ime && rezervacija.getStatus() == trazeniStatus) {
				trazeneRez.add(rezervacija);
				uspjeh = 1;
			}
		
		}
		
		if(uspjeh == 0) {
			System.out.println("ne postoje rezervacije za tu osobu");
			return;
		}
		
		for(Rezervacija rezervacija: trazeneRez) {
			rezervacija.ispis();
			System.out.println("*************************************");
		}
		
		
		
	}
	
	
	
	public ArrayList<Rezervacija> vratiRezervacije(){
		return Rezervacije.rezervacije;
	}
	
	
	public void dodajUslugu(int index, Dusluge usluga) {
		rezervacije.get(index).addUsluge(usluga);
	}
	
	public void izbrisiUslugu(int index, Dusluge usluga) {
		rezervacije.get(index).removeUsluga(usluga);
	}
	
	public void izbrisiRezervaciju(int index) {
		rezervacije.remove(index);
	}
	//PO ID STVARI
	public Rezervacija vratiPoID(int id) {
        for(Rezervacija rezervacija: rezervacije) {
            if(rezervacija.getID() == id) {
                return rezervacija;
            }
        }
        return null;
    }
	
	public void izbrisiPoID(int id) {
		for (Rezervacija rezervacija : rezervacije) {
			if (rezervacija.getID() == id) {
				rezervacije.remove(rezervacija);
				return;
			}
		}
	}
	
	
	
	public boolean promijeniStatus(int id, Status status) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
            return rezervacija.setStatus(status);
        }
		
		System.out.println("Nije pronadjena rezervacija sa tim ID LOSEEEEEEEEEEEEEEEEEE");
		return false;
		
		
	}
	
	public Status vratiStatus(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			return rezervacija.getStatus();
		}
		return null;
	}
	
	public void promijeniDatumPocetka(int id, int year, int month, int day) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.setDatumPocetka(year, month, day);
		}
	}
	
	public LocalDate vratiDatumPocetka(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			return rezervacija.getDatumPocetka();
		}
		return null;
	}
	
	public void promijeniDatumKraja(int id, int year, int month, int day) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.setDatumKraja(year, month, day);
		}
	}
	
	public LocalDate vratiDatumKraja(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			return rezervacija.getDatumKraja();
		}
		return null;
	}
	
	public void promijeniTip(int id, TipSobe tip) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.setTip(tip);
		}
	}
	
	public TipSobe vratiTip(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			return rezervacija.getTip();
		}
		return null;
	}
	
	public void dodajUsluguPoID(int id, Dusluge usluga) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.addUsluge(usluga);
		}
	}
	
	public void izbrisiUsluguPoID(int id, Dusluge usluga) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.removeUsluga(usluga);
		}
	}
	
	public void ispisUslugaPoID(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.ispisUsluga();
		}
	}
	
	public String vratiUslugePoID(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			return rezervacija.getUsluge().toString();
		}
		return null;
	}
	
	public String vratiKorisnickoIme(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			System.out.println(rezervacija.getKorisnickoIme());
			return rezervacija.getKorisnickoIme();
		}
		
		return null;
	}
	
	public int vratiCijenu(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			return rezervacija.getCijena();
		}
		return -1;
	}
	
	public void setCijena(int id, int cijena) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.setCijena(cijena);
		}
	}

	public void anulirajRezervaciju(int id) {
		Rezervacija rezervacija = vratiPoID(id);
		if (rezervacija != null) {
			rezervacija.anulirajRezervaciju();
		}
	}
	
	public void potpunoAnulirajRezervaciju(int id) { //isto je makne sa ove liste
		Rezervacija rezervacija = vratiPoID(id);
        if (rezervacija != null) {
        	rezervacija.anulirajRezervaciju();
            rezervacije.remove(rezervacija);
        }
    }
	
	public void clearAll() {
		rezervacije.clear();
	}
}

