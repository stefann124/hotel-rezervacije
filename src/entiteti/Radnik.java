package entiteti;

import java.time.LocalDate;


import enumi.*;

public class Radnik extends Osoba{
	
	protected String strucnaSprema;;
	protected int staz;
	protected int plata;
	protected VrstaKorisnika vrsta = VrstaKorisnika.GOST;
	
	
	
	
	
	
	//bez vrste
	public Radnik(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, int staz, int plata) {
		super(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka);
		this.strucnaSprema = strucnaSprema;
		this.staz = staz;
		setPlata(plata);
	}
	//sa vrstom
	public Radnik(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, int staz, int plata, VrstaKorisnika vrsta) {
		super(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka);
		this.strucnaSprema = strucnaSprema;
		this.staz = staz;
		setPlata(plata);
		this.vrsta = vrsta;
	}
	//mada kad citam iz fajla, ako uvjek uradim setPlata, onda je stalno povecava??? mozda cu morati da ispravim
	
	
	
	public VrstaKorisnika getVrsta() {
		return vrsta;
	}
	
	public Radnik() {
		super();
		this.strucnaSprema = "Neodredjeno";
		this.staz = 0;
		setPlata(550000);
	}
	
	public Radnik(String kIme) {
		super();
		this.strucnaSprema = "Neodredjeno";
		this.staz = 0;
		setPlata(55000);
		this.setKorisnickoIme(kIme);
	}
	
	public Radnik(String strucnaSprema, int staz, int plata) {
		this.strucnaSprema = strucnaSprema;
		this.staz = staz;
		setPlata(55000);
	}
	
	public Radnik(String strucnaSprema, int staz, int plata, VrstaKorisnika vrsta) {
		this.strucnaSprema = strucnaSprema;
		this.staz = staz;
		this.plata = plata;
		setPlata(55000);
	}
	
	
	

	public String getStrucnaSprema() {
		return strucnaSprema;
	}
	
	public void setStrucnaSprema(String strucnaSprema) {
		this.strucnaSprema = strucnaSprema;
	}
	public int getStaz() {
		return staz;
	}
	public void setStaz(int staz) {
		this.staz = staz;
	}
	public int getPlata() {
		return plata;
	}
	public void setPlata(int plata) {
		double tempPlata = plata;
		tempPlata = tempPlata * (1 + (staz/100));
		
		double spremaRacunar = 1;
		if (this.strucnaSprema.equals("Visa")) {
			spremaRacunar = 1.2;
		} else if (this.strucnaSprema.equals("Master")) {
			spremaRacunar = 1.4;
		} else if (this.strucnaSprema.equals("Doktor")) {
			spremaRacunar = 1.6;
		}
		
		tempPlata = tempPlata * spremaRacunar;
		
		this.plata = (int)tempPlata;
		System.out.println("Plata je: " + this.plata);
		
	}
	
	public void setPlataForced(int plata) {
		this.plata = plata;
	}
	
	public void setVrsta(VrstaKorisnika vrsta) {
		this.vrsta = vrsta;
	}
	
	public void setVrstaNumber(int Number) {
		if(Number == 1) {
			
			this.vrsta = VrstaKorisnika.GOST;
			
		}
		else if(Number == 2) {
			
			this.vrsta = VrstaKorisnika.SOBARICA;
			
		}
		else if(Number == 3) {
			
			this.vrsta = VrstaKorisnika.RECEPCIONER;
			
		}
		
		else if(Number == 4) {
			
			this.vrsta = VrstaKorisnika.ADMINISTRATOR;
			
		}
		else {
			System.out.println("Pogresan broj, moze od 1 do 4!!!!");
		}
		
	
		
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
		System.out.println("Strucna Sprema je je: " + this.strucnaSprema);
		System.out.println("Staz je: " + this.staz);
		System.out.println("Plata je: " + this.plata);
	}
	
	
	
	
}
