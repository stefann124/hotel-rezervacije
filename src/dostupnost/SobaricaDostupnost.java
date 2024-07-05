package dostupnost;

import java.time.LocalDate;
import java.util.ArrayList;

import entiteti.Osoba;
import entiteti.Soba;
import entiteti.Sobarica;
import izvjestajiLogika.SobariceIzvjestaji;
import projekat.Cjenovnici;
import projekat.DodatneUsluge;
import projekat.Korisnici;
import projekat.OsobeDostupnost;
import projekat.Sobe;

public class SobaricaDostupnost {
	private Korisnici korisnici;
	private Sobe sobe;
	private DodatneUsluge usluge;
	private Cjenovnici cjenovnici;
	private OsobeDostupnost osobeDostupnost;
	
	
	private static SobaricaDostupnost instance = null;
	
	
	private SobaricaDostupnost() {
		korisnici = Korisnici.getInstance();
		sobe = Sobe.getInstance();
		usluge = DodatneUsluge.getInstance();
		cjenovnici = Cjenovnici.getInstance();
		osobeDostupnost = OsobeDostupnost.getInstance();
	}
	
	
	public static SobaricaDostupnost getInstance() {
		if (instance == null) {
			instance = new SobaricaDostupnost();
		}
		return instance;
	}
	
	public Sobarica vratiNajslobodnijuSobaricu(Soba soba) {
		
		int minSoba = 0;
		Sobarica odabrana = null;
		
		for (Osoba sobarica : Korisnici.getInstance().vratiOsobe()) {
			
			 
			
			if (sobarica instanceof Sobarica) {
				Sobarica s = (Sobarica) sobarica;
				if ( odabrana == null || s.getSobe().size() <= odabrana.getSobe().size()) {
					minSoba = s.getSobe().size();
					odabrana = s;
				}
			}
		}
		
		return odabrana;
		
	}
	
	
	public void dodajSobu( Soba soba) {
		
		Sobarica sobarica = vratiNajslobodnijuSobaricu(soba);
		sobarica.addSoba(soba);
	}


	public void ukloniSobuSaSobarice(Soba soba) {
		//prodje kroz sve sobarice, i ako neka ima ovu sobu ukloni je
		for(Osoba osoba:Korisnici.getInstance().vratiOsobe() ) {
			if (osoba instanceof Sobarica) {
				Sobarica s = (Sobarica) osoba;
				if (s.getSobe().contains(soba)) {
					s.removeSoba(soba);
				}
			}
		}
		
	}
	
	public Object[][] vratiSobeSobariceZaTabelu(Osoba osoba){
		Sobarica sobarica = (Sobarica) osoba;
		ArrayList<Soba> njeneSobe = sobarica.getSobe();
		
		Object[][] sobe = listaUObject(njeneSobe);
		return sobe;
		
	}
	
	public Object[][] vratiSveSobeZaTabelu() {
		ArrayList<Soba> sobe = Sobe.getInstance().vratiListu();
		Object[][] sveSobe = listaUObject(sobe);
		return sveSobe;
	}
	
	public Object[][] listaUObject(ArrayList<Soba> sobe){
		
		Object[][] sveSobe = new Object[sobe.size()][3];
		for (int i = 0; i < sobe.size(); i++) {
			
			
			sveSobe[i][0] = sobe.get(i).getVrsta();
			sveSobe[i][1] = sobe.get(i).getStanje();
			sveSobe[i][2] = sobe.get(i).getID();
			
		}
		
		return sveSobe;
		
	}
	
	//OVO JE ZA IZVJESTAJ SADA
	public Object[] vratiSobaricuIzvjestaj(Sobarica sobarica, LocalDate datumOd, LocalDate datumDo) {
		Object[] objekat = new Object[4];
		objekat[0] = sobarica.getIme();
		objekat[1] = sobarica.getPrezime();
		objekat[2] = sobarica.getKorisnickoIme();
		objekat[3] = SobariceIzvjestaji.getInstance().brojCiscenja(sobarica, datumOd, datumDo);
		
		
		return objekat;
	}
	
	public Object[][] vratiSveSobariceIzvjestaj(LocalDate datumOd, LocalDate datumDo) {
		ArrayList<Sobarica> sobarice = new ArrayList<Sobarica>();
		for (Osoba osoba : Korisnici.getInstance().vratiOsobe()) {
			if (osoba instanceof Sobarica) {
				sobarice.add((Sobarica) osoba);
			}
		}

		Object[][] objekti = new Object[sobarice.size()][4];
		for (int i = 0; i < sobarice.size(); i++) {
			objekti[i] = vratiSobaricuIzvjestaj(sobarice.get(i), datumOd, datumDo);
		}
		return objekti;
	}
	
}
