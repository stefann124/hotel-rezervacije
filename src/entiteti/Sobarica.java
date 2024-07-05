package entiteti;

import java.time.LocalDate;
import java.util.ArrayList;

import enumi.Pol;
import enumi.VrstaKorisnika;

public class Sobarica extends Radnik{
	
	private ArrayList <Soba> sobe = new ArrayList<Soba>();
	
	public Sobarica(String ime, String prezime, Pol pol, LocalDate datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, int staz, int plata) {
		super(ime,  prezime,  pol,  datumRodjenja,  telefon,  adresa,
				korisnickoIme,  lozinka,  strucnaSprema,  staz,  plata);
		vrstaUpdater();
	}
	
	

	
	
	
	public Sobarica() {
		super();
		vrstaUpdater();
		
	}
	
	public Sobarica(String kIme) {
		super(kIme);
		vrstaUpdater();
		
	}
	
	public Sobarica(String strucnaSprema, int staz, int plata) {
		super(strucnaSprema,staz,plata);
		vrstaUpdater();
	}
	
	private void vrstaUpdater() {
		this.vrsta = VrstaKorisnika.SOBARICA;	
	}
	
	public void addSoba(Soba s) {
		sobe.add(s);
	}

	public void removeSoba(Soba s) {
		sobe.remove(s);
	}
	
	public ArrayList<Soba> getSobe() {
		return sobe;
	}
	
}
