package entiteti;

import java.time.LocalDate;

import enumi.Pol;
import enumi.VrstaKorisnika;

public class Administrator extends Radnik{
	
	

	public Administrator(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, int staz, int plata) {
		super(ime,  prezime,  pol,  datumRodjenja,  telefon,  adresa,
				korisnickoIme,  lozinka,  strucnaSprema,  staz,  plata);
		vrstaUpdater();
	}
	
	

	
	
	
	public Administrator() {
		super();
		vrstaUpdater();
		
	}
	
	public Administrator(String kIme) {
		super(kIme);
		vrstaUpdater();
		
	}
	
	public Administrator(String strucnaSprema, int staz, int plata) {
		super(strucnaSprema,staz,plata);
		vrstaUpdater();
	}
	
	private void vrstaUpdater() {
		this.vrsta = VrstaKorisnika.ADMINISTRATOR;	
	}
	

	
}
