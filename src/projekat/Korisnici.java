package projekat;

import java.time.LocalDate;
import enumi.VrstaKorisnika;
import java.util.ArrayList;
import entiteti.*;
import enumi.*;

public class Korisnici {
	
	private static Korisnici instance = new Korisnici();
	private static ArrayList<Osoba> korisnici = new ArrayList<Osoba>();
	
	private Korisnici() {

	}
	
	public static Korisnici getInstance() {
		if (instance == null) {
			instance = new Korisnici();
		}
		return instance;
	}
	
	
	
	public void dodajKorisnika(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka) {
		Korisnik noviKorisnik = new Korisnik( ime,  prezime,  pol,  datumRodjenja,  telefon,  adresa,
				 korisnickoIme,  lozinka);
		
		if (korisnickoImeZauzeto(korisnickoIme)) {
			System.out.println("Korisnicko ime je zauzeto");
			return;
		}
		
		korisnici.add(noviKorisnik);
		
	}
	public void dodajKorisnika() {
		Korisnik noviKorisnik = new Korisnik();
		
		korisnici.add(noviKorisnik);
	}
	
	
	public void dodajKorisnika(String kIme) {
		Korisnik noviKorisnik = new Korisnik(kIme);
		
		korisnici.add(noviKorisnik);
	}
	
	public void ukloniOsobu(String kIme) {
		Osoba zaUklanjanje;
		try {
			zaUklanjanje = Indentifikacija(kIme);
		}
		catch(Exception e) {
			System.out.println("Usro si ga");
			return;
		}
		
		korisnici.remove(zaUklanjanje);
		
	}
	
	public ArrayList<Osoba> vratiOsobe(){
		return Korisnici.korisnici;
	}
	
	
	
	
	public Osoba Indentifikacija(String korisnickoIme) throws Exception {
		for(Osoba osoba: korisnici) {
			if(osoba.getKorisnickoIme() == korisnickoIme) {
				return osoba;
			}
		}
		
		throw new Exception("Nije pronadjen takav korisnik");
		
	}
	
	
	
	
	
	
	public void ispisSvih() {
		for(Osoba osoba: korisnici) {
			osoba.ispis();
			System.out.println("****************************************************************");
		}
	}
	
	/* dodavanje radnika kao zavrsnica svega*/
	
	
	
	public void dodajRadnika(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, int staz, int plata, VrstaKorisnika vrsta) {
		
		Osoba novRadnik = null;
		
		if(vrsta == VrstaKorisnika.ADMINISTRATOR) {
			 novRadnik = (Administrator) new Administrator(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka, strucnaSprema, staz, plata);
		}else if (vrsta == VrstaKorisnika.RECEPCIONER) {
			 novRadnik = (Recepcioner) new Recepcioner(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka, strucnaSprema, staz, plata);
		}else if (vrsta == VrstaKorisnika.SOBARICA) {
			 novRadnik =(Sobarica) new Sobarica(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka, strucnaSprema, staz, plata);
			 System.out.println("SOBARICA JE DODATA VUUUU");
		}
		
		if (korisnickoImeZauzeto(korisnickoIme)) {
			System.out.println("Korisnicko ime je zauzeto");
			return;
		}
		
		korisnici.add(novRadnik);
		
	}
	
	
	
	public void postaviVrstu(String korisnickoIme, VrstaKorisnika vrsta) {
		
		Radnik korisnik;
		
		
		try {
			korisnik = (Radnik) Indentifikacija(korisnickoIme);
		}
		catch(Exception e) {
			System.out.println("neuspjesno");
			return;
		}
		System.out.println("uspjesno");
		korisnik.setVrsta(vrsta);
		
		
	}
	
	public boolean korisnickoImeZauzeto(String korisnickoIme) {
		
		for (Osoba osoba : korisnici) {
			if (osoba.getKorisnickoIme().equals(korisnickoIme)) {
				return true;
			}
		}
		
		return false;
		
	}
	
	public void setIme(String korisnickoIme, String novoIme) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		osoba.setIme(novoIme);
	}
	
	public String getIme(String korisnickoIme) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		return osoba.getIme();
	}
	
	public void setPrezime(String korisnickoIme, String novoPrezime) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		osoba.setPrezime(novoPrezime);
	}
	
	public String getPrezime(String korisnickoIme) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		return osoba.getPrezime();
	}
	
	public void setPol(String korisnickoIme, Pol noviPol) throws Exception {
        Osoba osoba = Indentifikacija(korisnickoIme);
        osoba.setPol(noviPol);
    }
	
	public Pol getPol(String korisnickoIme) throws Exception {
        Osoba osoba = Indentifikacija(korisnickoIme);
        return osoba.getPol();
    }
	
	public void setDatumRodjenja(String korisnickoIme, int godina, int mjesec, int dan) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		osoba.setDate(godina, mjesec, dan);
	}
	
	public LocalDate getDatumRodjenja(String korisnickoIme) throws Exception {
        Osoba osoba = Indentifikacija(korisnickoIme);
        return osoba.getDate();
    }

	public void setTelefon(String korisnickoIme, String noviTelefon) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		osoba.setTelefon(noviTelefon);
	}
	
	public String getTelefon(String korisnickoIme) throws Exception {
        Osoba osoba = Indentifikacija(korisnickoIme);
        return osoba.getTelefon();
    }
	
	public void setAdresa(String korisnickoIme, String novaAdresa) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
        osoba.setAdresa(novaAdresa);
    }
	
	public String getAdresa(String korisnickoIme) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		return osoba.getAdresa();
	}
	
	public void setLozinka(String korisnickoIme, String novaLozinka) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		osoba.setLozinka(novaLozinka);
	}
	
	public String getLozinka(String korisnickoIme) throws Exception {
		Osoba osoba = Indentifikacija(korisnickoIme);
		return osoba.getLozinka();
	}
	
	public void setStrucnaSprema(String korisnickoIme, String novaStrucnaSprema) throws Exception {
		Radnik radnik = (Radnik) Indentifikacija(korisnickoIme);
		radnik.setStrucnaSprema(novaStrucnaSprema);
	}
	
	public String getStrucnaSprema(String korisnickoIme) throws Exception {
		Radnik radnik = (Radnik) Indentifikacija(korisnickoIme);
		return radnik.getStrucnaSprema();
	}
	
	public void setStaz(String korisnickoIme, int noviStaz) throws Exception {
		Radnik radnik = (Radnik) Indentifikacija(korisnickoIme);
		radnik.setStaz(noviStaz);
	}
	
	public String getStaz(String korisnickoIme) throws Exception {
		Radnik radnik = (Radnik) Indentifikacija(korisnickoIme);
		return Integer.toString(radnik.getStaz());
	}
	
	public void setPlata(String korisnickoIme, int novaPlata) throws Exception {
		Radnik radnik = (Radnik) Indentifikacija(korisnickoIme);
		radnik.setPlata(novaPlata);
	}
	
	public int getPlata(String korisnickoIme) throws Exception {
		Radnik radnik = (Radnik) Indentifikacija(korisnickoIme);
		return radnik.getPlata();
	}

	public void dodajKorisnika(Osoba osoba) {
		korisnici.add(osoba);
    }
	
	public void UkloniOsobuPoKimenu(String korisnickoIme) {
		Osoba osoba2 = null;
		for (Osoba osoba : korisnici) {
			if (osoba.getKorisnickoIme() == korisnickoIme) {
				
				preduslovUklanjanja(osoba);
				
				osoba2 = osoba;
				
				
				
			}
		}
		
		korisnici.remove(osoba2);
	}
	
	private void preduslovUklanjanja(Osoba osoba) {
		ArrayList<Rezervacija> rezervacije = osoba.getRezervacije();
		ArrayList<Rezervacija> rezervacijeZaUklanjanje = new ArrayList<Rezervacija>();
		for (Rezervacija rezervacija : rezervacije) {
			rezervacijeZaUklanjanje.add(rezervacija);
		}
		
		for (Rezervacija rezervacija : rezervacijeZaUklanjanje) {
			rezervacija.anulirajRezervaciju();
		}
		
	}
	
	public void clearAll() {
		korisnici.clear();
	}

	public Korisnik getOsoba(String string) {
		for (Osoba osoba : korisnici) {
			if (osoba.getKorisnickoIme().equals(string)) {
				return (Korisnik) osoba;
			}
		}
		return null;
	}
		
}
	
	
	









