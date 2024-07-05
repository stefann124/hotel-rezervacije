package dostupnost;

import java.time.LocalDate;
import java.util.ArrayList;

import entiteti.Administrator;
import entiteti.Korisnik;
import entiteti.Osoba;
import entiteti.Radnik;
import entiteti.Recepcioner;
import entiteti.Sobarica;
import enumi.Pol;
import enumi.VrstaKorisnika;
import projekat.Korisnici;
import projekat.OsobeDostupnost;

public class KorisniciDostupnost {
	
	
	private static KorisniciDostupnost instance = null;
	
	private KorisniciDostupnost() {

	}
	
	public static KorisniciDostupnost getInstance() {
		if (instance == null) {
			instance = new KorisniciDostupnost();
		}
		return instance;
	}
	
	
	public Object[][] SviKorisniciZaTabelu() {
		ArrayList<Osoba> osobe = Korisnici.getInstance().vratiOsobe();
		
		
		Object[][] objekti = new Object[osobe.size()][12];
		for (int i = 0; i < osobe.size(); i++) {
			objekti[i] = korisnikUObject(osobe.get(i));
		}
		return objekti;
	}
	
	public Object[] korisnikUObject(Osoba osoba) {
		Object[] objekat = new Object[12];
        objekat[0] = osoba.getIme();
        objekat[1] = osoba.getPrezime();
        objekat[2] = osoba.getKorisnickoIme();
        objekat[3] = osoba.getLozinka();
        objekat[4] = osoba.getDate();
        objekat[5] = osoba.getPol();
        objekat[6] = osoba.getAdresa();
        objekat[7] = osoba.getTelefon();
        objekat[8] = "";
        objekat[9] = "";
        objekat[10] = "";
        objekat[11] = "";
        
        
        
        
        switch (osoba.getVrsta()) {
		case GOST:
			objekat[8] = VrstaKorisnika.GOST;
			break;
		case SOBARICA:
			objekat[8] = VrstaKorisnika.SOBARICA;
			objekat[9] = ((Radnik) osoba).getStrucnaSprema();
			objekat[10] = ((Radnik) osoba).getStaz();
			objekat[11] = ((Radnik) osoba).getPlata();
			break;
		case RECEPCIONER:
			objekat[8] = VrstaKorisnika.RECEPCIONER;
			objekat[9] = ((Radnik) osoba).getStrucnaSprema();
			objekat[10] = ((Radnik) osoba).getStaz();
			objekat[11] = ((Radnik) osoba).getPlata();
			break;
		case ADMINISTRATOR:
			objekat[8] = VrstaKorisnika.ADMINISTRATOR;
			objekat[9] = ((Radnik) osoba).getStrucnaSprema();
			objekat[10] = Integer.toString(((Radnik) osoba).getStaz());
			objekat[11] = Integer.toString(((Radnik) osoba).getPlata());
			break;
        }
     
        return objekat;
        
	}
	
// funkcije za provjeru
	private boolean notEmpty(String s) {
		return s != null && !s.isEmpty();
	}
	
	private boolean onlyNumbers(String s) {
		return s.matches("[0-9]+");
	}
	
	private boolean isDate(String s) {
		return s.matches("\\d{4}-\\d{2}-\\d{2}");
    }
	
	
	private boolean isAcceptable(String ime, String prezime, Pol pol, String datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, String staz, String plata, VrstaKorisnika vrsta, boolean edit) {
		boolean acceptable = true;
		
		if (!notEmpty(ime)) {
			acceptable = false;
		}
		if (!notEmpty(prezime)) {
			acceptable = false;
		}
		if (pol == null) {
			acceptable = false;
		}
		if (!isDate(datumRodjenja)) {
			acceptable = false;
		}
		if (!notEmpty(telefon)) {
			acceptable = false;
		}
		if (!notEmpty(adresa)) {
			acceptable = false;
		}
		if (!notEmpty(korisnickoIme)) {
			acceptable = false;
		}
		if (!notEmpty(lozinka)) {
			acceptable = false;
		}
		if (vrsta == null) {
			acceptable = false;
		}
		
		Osoba osoba = OsobeDostupnost.getInstance().vratiOsobu(korisnickoIme);
		if (osoba != null && !edit) {
			acceptable = false;
		}
		
		if (vrsta != VrstaKorisnika.GOST) {
			if (!notEmpty(strucnaSprema)) {
				acceptable = false;
			}
			if (!onlyNumbers(staz)) {
				acceptable = false;
			}
			if (!onlyNumbers(plata)) {
				acceptable = false;
			}
		} else { // dakle ako jeste gost, ove vrednosti bi trebale da su "";
			if (notEmpty(strucnaSprema) || notEmpty(staz) || notEmpty(plata)) {
				acceptable = false;
			}
		}
		
		return acceptable;
		
		
	}


// kraj funkcija za provjeru

	public boolean addOsoba(String ime, String prezime, Pol pol, String datumRodjenja, String telefon, String adresa,
            String korisnickoIme, String lozinka, String strucnaSprema, String staz, String plata, VrstaKorisnika vrsta) {
        if (!isAcceptable(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka, strucnaSprema, staz, plata, vrsta,false)) {
            return false;
        }
        Osoba osoba = null;
        
       if(vrsta == VrstaKorisnika.GOST) {
    	   Korisnici.getInstance().dodajKorisnika(ime, prezime, pol, LocalDate.parse(datumRodjenja), telefon, adresa, korisnickoIme, lozinka);
       } else {
    	   Korisnici.getInstance().dodajRadnika(ime, prezime, pol, LocalDate.parse(datumRodjenja), telefon, adresa, korisnickoIme, lozinka, strucnaSprema,
    			   Integer.parseInt(staz),Integer.parseInt(plata), vrsta);
       }
        
       
        return true;
    }
	
	
	public boolean editOsoba(String ime, String prezime, Pol pol, String datumRodjenja, String telefon, String adresa,
			String korisnickoIme, String lozinka, String strucnaSprema, String staz, String plata, VrstaKorisnika vrsta, String korisnickoImeOld) {
		if (!isAcceptable(ime, prezime, pol, datumRodjenja, telefon, adresa, korisnickoIme, lozinka, strucnaSprema,
				staz, plata, vrsta,true)) {
			return false;
		}
		Osoba osoba = OsobeDostupnost.getInstance().vratiOsobu(korisnickoImeOld);
		if (osoba == null) {
			return false;
		}
		
		osoba.setIme(ime);
		osoba.setPrezime(prezime);
		osoba.setPol(pol);
		osoba.setDate(LocalDate.parse(datumRodjenja));
		osoba.setTelefon(telefon);
		osoba.setAdresa(adresa);
		osoba.setKorisnickoIme(korisnickoIme);
		osoba.setLozinka(lozinka);
		osoba.setVrsta(vrsta);
		
		if (vrsta != VrstaKorisnika.GOST) {
			((Radnik) osoba).setStrucnaSprema(strucnaSprema);
			((Radnik) osoba).setStaz(Integer.parseInt(staz));
			((Radnik) osoba).setPlata(Integer.parseInt(plata));
		}
		
		return true;
	}
}

	

