package entiteti;

import java.time.LocalDate;
import java.util.ArrayList;

import enumi.Pol;
import enumi.VrstaKorisnika;

abstract public class Osoba {
	
	
	
	protected String ime;
	protected String prezime;
	protected Pol pol;
	protected LocalDate datumRodjenja;
	protected String telefon;
	protected String adresa;
	protected String korisnickoIme;
	protected String lozinka;
	protected ArrayList<Rezervacija> rezervacije = new ArrayList<Rezervacija>();
	
	public Osoba(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka) {
		super();
		this.ime = ime;
		this.prezime = prezime;
		this.pol = pol;
		this.datumRodjenja = datumRodjenja;
		this.telefon = telefon;
		this.adresa = adresa;
		this.korisnickoIme = korisnickoIme;
		this.lozinka = lozinka;
	}
	
	public Osoba() {
		this.ime = "";
		this.prezime = "";
		this.pol = Pol.MUSKO;
		this.datumRodjenja = LocalDate.now();
		this.telefon = "";
		this.adresa = "";
		this.korisnickoIme = "";
		this.lozinka = "";
	}
	
	
	
	
	
	public String getIme() {
		return ime;
	}
	public void setIme(String ime) {
		this.ime = ime;
	}
	public String getPrezime() {
		return prezime;
	}
	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}
	public Pol getPol() {
		return pol;
	}
	public void setPol(Pol pol) {
		this.pol = pol;
	}
	
	public void setPolNum(int num) {
		if(num == 1) {
			this.pol = Pol.MUSKO;
		}
		else if(num == 2) {
			this.pol = Pol.ZENSKO;
			
		}
		else {
			System.out.println("Los broj");
			return;
		}
	}
	public String getTelefon() {
		return telefon;
	}
	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}
	public String getAdresa() {
		return adresa;
	}
	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}
	public String getKorisnickoIme() {
		return korisnickoIme;
	}
	public void setKorisnickoIme(String korisnickoIme) {
		this.korisnickoIme = korisnickoIme;
	}
	public String getLozinka() {
		return lozinka;
	}
	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}
	
	
	public void setDate(int year, int month, int day) {
		this.datumRodjenja = LocalDate.of(year, month, month);
	}
	
	public LocalDate getDate() {
		return this.datumRodjenja;
	}
	
	public void addRezervacija(Rezervacija rezervacija) {
		this.rezervacije.add(rezervacija);
	
	}
	
	public void removeRezervacija(Rezervacija rezervacija) {
		this.rezervacije.remove(rezervacija);
	}
	
	public ArrayList<Rezervacija> getRezervacije() {
		return this.rezervacije;
	}
	
	
	
	
	 abstract public void ispis();
	 abstract public VrstaKorisnika getVrsta();

	public abstract void setVrsta(VrstaKorisnika vrsta);

	public void setDate(LocalDate localDate) {
		this.datumRodjenja = localDate;
		
	}
	

}
