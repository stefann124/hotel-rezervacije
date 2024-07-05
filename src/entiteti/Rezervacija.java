package entiteti;

import java.time.LocalDate;
import java.util.ArrayList;
import enumi.*;
import projekat.Cjenovnici;
import projekat.DostupnostDinamicna;
import projekat.OsobeDostupnost;



public class Rezervacija {
	
	
	
	
	private Status status = Status.NA_CEKANJU;
	private LocalDate datumPocetka;
	private LocalDate datumKraja;
	private TipSobe tip;
	private Soba soba = null;
	private String korisnickoIme;
	private Osoba osoba = null;
	private ArrayList<Dusluge> usluge = new ArrayList<Dusluge>();
	private int cijena;
	private int ID;
	private LocalDate datumKreacije = LocalDate.now();
	
	
	
	public Rezervacija(Status status, int yearP, int monthP, int dayP, int yearK, int monthK, int dayK, TipSobe tip, String korisnickoIme) {
		super();
		this.status = status;
		this.datumPocetka = LocalDate.of(yearP, monthP, dayP);
		this.datumKraja = LocalDate.of(yearK, monthK, dayK);
		this.tip = tip;
		//setSoba(); // znaci ako je poslije ovog poziva soba null onda nema slobodne sobe
		this.korisnickoIme = korisnickoIme;
		setOsoba(); // mada bi ove stvari mogo da dodam i kod setMetoda?
		izracunajCijenu();
	}
	
	public Rezervacija(Status status, LocalDate datumPocetka, LocalDate datumKraja, TipSobe tip, String korisnickoIme,
			ArrayList<Dusluge> usluge, Soba soba, int cijena) {
		super();
		this.status = status;
		this.datumPocetka = datumPocetka;
		this.datumKraja = datumKraja;
		this.tip = tip;
		this.soba = soba;
		this.korisnickoIme = korisnickoIme;
		this.usluge = usluge;
		this.cijena = cijena;
		setOsoba();
	}
		
	
	
	private void setSoba() {
		DostupnostDinamicna dostupnost = DostupnostDinamicna.getInstance();
		this.soba = dostupnost.vratiSlobodnuSobu(tip, datumPocetka, datumKraja);
	}
	
	private void setOsoba() {
		OsobeDostupnost osobe = OsobeDostupnost.getInstance();
		this.osoba = osobe.vratiOsobu(korisnickoIme);
		
		if (this.osoba != null) {
            this.osoba.addRezervacija(this);
        }
		
	}
		
		
	public Soba getSoba() {
        return this.soba;
    }
		
	
	public String getKorisnickoIme() {
		return korisnickoIme;
	}
	public void setKorisnickoIme(String korisnickoIme) {
		this.korisnickoIme = korisnickoIme;
	}
	public Status getStatus() {
		return status;
	}
	public boolean setStatus(Status status) {
		
		System.out.println("cijena je: " + this.cijena);
		System.out.println("Status je: " + status);
		
		if (status == Status.POTVRDJENA && this.status == Status.POTVRDJENA) {
			return true;
		}
		
		
		if (status == Status.ODBIJENA || status == Status.OTKAZANA || status == Status.NA_CEKANJU) {
			this.soba = null;
			this.status = status;
			
			if(status == Status.ODBIJENA) {
				System.out.println("Rezervacija je odbijena");
				this.cijena = 0;
				System.out.println("cijena je: " + this.cijena);
			}
			
			return true;
		}
		
		else if (status == Status.POTVRDJENA) {
			setSoba();
			//pokusa da namjesti sobu, ako nema slobodnih soba, onda ce soba ostati null
			if (this.soba == null) {
                this.status = Status.NA_CEKANJU;
                return false; 
            } else { //DAKLE AKO JESTE NASO SOBU!!!
            	this.status = Status.POTVRDJENA;
            }
			
			
			
		}
		
		return true;
		
	}
	public LocalDate getDatumPocetka() {
		return datumPocetka;
	}
	public void setDatumPocetka(int year, int month, int day) {
		this.datumPocetka = LocalDate.of(year, month, day);
	}
	public LocalDate getDatumKraja() {
		return datumKraja;
	}
	public void setDatumKraja(int year, int month, int day) {
		this.datumKraja = LocalDate.of(year, month, day);
	}
	
	public void setTip(TipSobe tip) {
		this.tip = tip;
	}
	
	public TipSobe getTip() {
		return this.tip;
	}
	
	public void addUsluge(Dusluge usluga) {
		if(usluga == null) {
			System.out.println("Usluga je null KO JE PROSLIJEDIO NULL USLUGU?");
		}
		usluge.add(usluga);
		izracunajCijenu();
	}
	
	public void removeUsluga(Dusluge usluga) {
		usluge.remove(usluga);
		izracunajCijenu();
	}
	
	public ArrayList<Dusluge> getUsluge() {
		return this.usluge;
	}
	
	public void ispisUsluga() {
		System.out.print("Dostupne usluge su: ");
		if(usluge != null) {
		
			for(Dusluge usluga: usluge) {
				System.out.print(usluga + " ");
			}
			System.out.println();
		}
		else {
			System.out.println("nista");
		}
	
	
	}
	
	
	public void ispis() {
		System.out.println("Korisnicko ime je: " + this.korisnickoIme);
		System.out.println("status je: " + this.status);
		System.out.println("Datum pocetka je: " + this.datumPocetka);
		System.out.println("Datum kraja je " + this.datumKraja);
		System.out.println("Tip sobe je: " + this.tip);
		ispisUsluga();
	}
	
	
	//funkcija koja racuna cijenu, koristei cjenovnik
	public void izracunajCijenu() {
		Cjenovnici cjenovnici = Cjenovnici.getInstance();
		int cijena = cjenovnici.izracunajCijenu(this.tip, this.datumPocetka, this.datumKraja, this.usluge);
		this.cijena = cijena;
	}
	
	public void setID(int id) {
		this.ID = id;
	}
	
	public int getID() {
		return this.ID;
	}
	
	public void setCijena(int cijena) {
		this.cijena = cijena;
	}
	
	public int getCijena() {
		return this.cijena;
	}
	
	public void anulirajRezervaciju() {
		this.status = Status.OTKAZANA; 
		this.soba = null;
		osoba.removeRezervacija(this);
		this.osoba = null;
	}

	public LocalDate getDatumKreacije() {
		return datumKreacije;
	}

	public void setDatumKreacije(LocalDate datumKreacije) {
		this.datumKreacije = datumKreacije;
	}

	public Osoba getOsoba() {
		return this.osoba;
	}
	

	
}
