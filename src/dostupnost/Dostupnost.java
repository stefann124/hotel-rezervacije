package dostupnost;

import java.util.ArrayList;

import javax.swing.JFrame;

import entiteti.Osoba;
import entiteti.Rezervacija;
import enumi.Dusluge;
import enumi.Status;
import enumi.TipSobe;
import enumi.VrstaKorisnika;
import projekat.Cjenovnici;
import projekat.DodatneUsluge;
import projekat.Korisnici;
import projekat.OsobeDostupnost;
import projekat.Sobe;
import view.AdminFrame;
import view.GuestFrame;
import view.LoginDialog;
import view.RecepcionerFrame;
import view.SobaricaFrame;

public class Dostupnost {
	
	private Osoba currentLogin;
	private String korisnickoIme = "";
	
	private Korisnici korisnici;
	private Sobe sobe;
	private DodatneUsluge usluge;
	private Cjenovnici cjenovnici;
	private OsobeDostupnost osobeDostupnost;
	private boolean loggedOut = false;
	
	
	private static Dostupnost instance = null;
	
	
	private Dostupnost() {
		korisnici = Korisnici.getInstance();
		sobe = Sobe.getInstance();
		usluge = DodatneUsluge.getInstance();
		cjenovnici = Cjenovnici.getInstance();
		osobeDostupnost = OsobeDostupnost.getInstance();
	}
	
	
	public static Dostupnost getInstance() {
		if (instance == null) {
			instance = new Dostupnost();
		}
		return instance;
	}
	
	//dodo novo samo da mi vrati ko je trentutno login-ovan
	public Osoba getCurrentLogin() {
		return currentLogin;
	}
	
	
	public boolean login(String korisnickoIme) {
		currentLogin = osobeDostupnost.vratiOsobu(korisnickoIme);
		
		
		return currentLogin != null;
	}
	
	// vrati null ako korisnik ne postoji ili je sifra netacna, inace vrati korisnika
	public Osoba determineLogin(String korisnickoIme, String lozinka) {
		Osoba osoba = osobeDostupnost.vratiOsobu(korisnickoIme);
		if (osoba != null && osoba.getLozinka().equals(lozinka)) {
			this.currentLogin = osoba;
			this.korisnickoIme = korisnickoIme;
			return osoba;
		}
		return null;
	}
	
	
	public Object[][] vratiRezervacijeZaTablu() {
		return osobeDostupnost.vratiRezervacijeZaTablu(currentLogin);
	}
	
	
	//ZA DODAVANJE REZERVACIJE ********************************************************************************************************************
	public boolean isEmpty(String osobina) {
		if (osobina == null || osobina.equals("")) {
			return true;
		}
		return false;
	}
	
	public boolean isDate(String date) {
		if (date == null || date.length() != 10) {
            return false;
        }
        for (int i = 0; i < 10; i++) {
            if (i == 4 || i == 7) {
                if (date.charAt(i) != '-') {
                    return false;
                }
            } else {
                if (date.charAt(i) < '0' || date.charAt(i) > '9') {
                    return false;
                }
            }
        }
        return true;
    }
	
	
	public boolean containsAt(String email) {
		if (email == null || email.equals("")) {
            return false;
        }
        if (!email.contains("@")) {
            return false;
        }
        return true;
    }
	
	
//Pretvaranja **************************************************************************************************************************
	
	public Dusluge stringUDuslugu(String dusluga) {
		if (dusluga.equals("DORUCAK")) {
			return Dusluge.DORUCAK;
		} else if (dusluga.equals("RUCAK")) {
			return Dusluge.RUCAK;
		} else if (dusluga.equals("VECERA")) {
			return Dusluge.VECERA;
		} else if (dusluga.equals("BAZEN")) {
			return Dusluge.BAZEN;
		} else if (dusluga.equals("SPA_CENTAR")) {
			return Dusluge.SPA_CENTAR;
		} else {
			return null;
		}
		
	}
	
	
	public ArrayList<Dusluge> stringUDusluge(String dusluge) {
		ArrayList<Dusluge> line = new ArrayList<Dusluge>();
		String[] split = dusluge.split(",");
		for (String s : split) {
			if(s.equals("DORUCAK") || s.equals("RUCAK") || s.equals("VECERA") || s.equals("BAZEN") || s.equals("SPA_CENTAR")){
			line.add(stringUDuslugu(s));
			}
		}
		return line;
	}
	
	//funkcija koja pretvara datum yyyy-mm-dd u niz od 3 integera
	public int[] stringUDatum(String datum) {
		int[] date = new int[3];
		String[] split = datum.split("-");
		for (int i = 0; i < 3; i++) {
			date[i] = Integer.parseInt(split[i]);
		}
		return date;
	}
	
	public Rezervacija vratiRezervacijeZaTablu(String pocetak, String kraj, TipSobe tip, String usluge) {
        
		if(!isDate(pocetak) || !isDate(kraj) || tip == null || usluge == null) {
			return null;
		}
		
		int[] pocetakDate = stringUDatum(pocetak);
		int[] krajDate = stringUDatum(kraj);
		ArrayList<Dusluge> uslugeList = stringUDusluge(usluge);
		
		Rezervacija rez = new Rezervacija(Status.NA_CEKANJU, pocetakDate[0], pocetakDate[1], pocetakDate[2], krajDate[0], krajDate[1], krajDate[2], tip, this.korisnickoIme);
		for (Dusluge usluga : uslugeList) {
			rez.addUsluge(usluga);
		}
		return rez;
	}
		
  //SOBARICA
	
	public Object[][] vratiSobeSobariceZaTablu(){
		return SobaricaDostupnost.getInstance().vratiSobeSobariceZaTabelu(currentLogin);
	}
	
	// **** zarad main-a
	
	public boolean izaberiFrame() {
		
		if (currentLogin == null) {
			return false;
		}
		
		VrstaKorisnika vrsta = currentLogin.getVrsta();
		switch (vrsta) {
		case GOST:
			GuestFrame frame = new GuestFrame();
			frame.setVisible(true);
			break;
		case SOBARICA:
			SobaricaFrame frameSobarica = new SobaricaFrame();
			frameSobarica.setVisible(true);
			break;
		case RECEPCIONER:
			RecepcionerFrame frameRecepcioner = new RecepcionerFrame();
			frameRecepcioner.setVisible(true);
			break;
		case ADMINISTRATOR:
			AdminFrame frameAdministrator = new AdminFrame();
			frameAdministrator.setVisible(true);
			break;
			
		}
		
		return false; // ideja je da ovi frejmovi imaju dugme ekstra za zatvaranje, kad je kliknuto, vraca se true ovdje
		
	}
	
	// za dozvoljeni pristup
	
	public static VrstaKorisnika currentLoginLevel() {
		return instance.currentLogin.getVrsta();
	}
	
	public static boolean isAdmin() {
		return instance.currentLogin.getVrsta() == VrstaKorisnika.ADMINISTRATOR;
    }
	
	public static boolean isAdminOrRecepcioner() {
		return instance.currentLogin.getVrsta() == VrstaKorisnika.ADMINISTRATOR || instance.currentLogin.getVrsta() == VrstaKorisnika.RECEPCIONER;
    
	}
	
	
	// za repetitivnost
	
	public boolean isLoggedOut() {
		return loggedOut;
	}
	
	public void setLoggedOut(boolean loggedOut) {
		this.loggedOut = loggedOut;
	}

	
	public void falseQuit(JFrame closingParent) {
		closingParent.dispose();
		
		JFrame dummyFrame = new JFrame();
		System.out.println("Kraj programa2");
		LoginDialog.createLoginDialog(dummyFrame);
		Dostupnost dostupnost = Dostupnost.getInstance();
		dostupnost.izaberiFrame();
	}


	public void clearAll() {
		this.currentLogin = null;
		this.korisnickoIme = "";
		
		
	}
}
