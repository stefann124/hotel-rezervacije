package entiteti;

import java.time.LocalDate;
import enumi.*;



public class Korisnik extends Osoba {
	
	protected VrstaKorisnika vrsta = VrstaKorisnika.GOST;
	
	
	public Korisnik(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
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
	
	
	public Korisnik() {
		this.ime = "";
		this.prezime = "";
		this.pol = Pol.MUSKO;
		this.datumRodjenja = LocalDate.now();
		this.telefon = "";
		this.adresa = "";
		this.korisnickoIme = "";
		this.lozinka = "";
	}
	
	public Korisnik(String korisnickoIme) {
		this.ime = "";
		this.prezime = "";
		this.pol = Pol.MUSKO;
		this.datumRodjenja = LocalDate.now();
		this.telefon = "";
		this.adresa = "";
		this.korisnickoIme = korisnickoIme;
		this.lozinka = "";
	}
	
	
	 public void ispis() {
		System.out.println("Korisnicko ime je: " + this.korisnickoIme);
		System.out.println("Lozinka je: " + this.lozinka);
		System.out.println("Vrsta je: " + this.vrsta);
		System.out.println("Ime je: " + this.ime);
		System.out.println("Prezime je: " + this.prezime);
		System.out.println("Prezime je: " + this.prezime);
		System.out.println("Vrsta je: " + this.vrsta);
		System.out.println("Pol je: " + this.pol);
		System.out.println("Telefon je: " + this.telefon);
		System.out.println("Adresa je: " + this.adresa);
		System.out.println("Datum rodjenja je: " + this.datumRodjenja);
	}
	 
	public VrstaKorisnika getVrsta() {
		return vrsta;
	}
	
	public void setVrsta(VrstaKorisnika vrsta) {
		this.vrsta = vrsta;
	}
	
	
}



