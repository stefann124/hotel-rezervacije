package dostupnost;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;

import entiteti.Soba;
import enumi.OsobinaSobe;
import enumi.TipSobe;
import enumi.Zauzetost;
import izvjestajiLogika.SobeIzvjestaji;
import projekat.Sobe;


public class SobaDostupnost {
	
	private static SobaDostupnost instance = null;
	
	private SobaDostupnost() {

	}
	
	public static SobaDostupnost getInstance() {
		if (instance == null) {
			instance = new SobaDostupnost();
		}
		return instance;
	}
	
	public Object[] sobaUObjekat (Soba soba) {
		Object[] objekat = new Object[3];
        objekat[2] = soba.getID();
        objekat[0] = soba.getVrsta();
        objekat[1] = soba.getStanje(); 
        return objekat;
    
	}
	
	public Object[][] sveSobeZaTabelu() {
		ArrayList<Soba> sobe = Sobe.getInstance().vratiListu();
		Object[][] objekti = new Object[sobe.size()][3];
		for (int i = 0; i < sobe.size(); i++) {
			System.out.println("SOBA ODRADJENA");
			objekti[i] = sobaUObjekat(sobe.get(i));
		}
		return objekti;
	}
	
	public Object[][] spremneSobeZaTabelu(){
		ArrayList<Soba> sobe = Sobe.getInstance().vratiListu();
		Object[][] objekti = new Object[sobe.size()][3];
		for (int i = 0; i < sobe.size(); i++) {
			if(sobe.get(i).getStanje() == Zauzetost.SLOBODNA) {
                objekti[i] = sobaUObjekat(sobe.get(i));
            }
		}
		return objekti;
	}
	
	
	//za dodavanje
	public boolean addSobu(TipSobe vrsta, Zauzetost stanje) {
		
		Sobe.getInstance().DodajSobu(vrsta,stanje);
		// u sustini ne moze da ne uspije jer ce biti samo na odabir
		return true;
		
	}
	
	public boolean editSobu(int id, TipSobe vrsta, Zauzetost stanje) {
		Sobe sobe = Sobe.getInstance();
		sobe.setStanje(id, stanje);
		sobe.setVrsta(id, vrsta);
		return true;
		
		
	}
	
	//dodatak za SobeIzvjestai
	public Object[] SobauObjekatIzvjestaji(Soba soba) {
		Object[] objekat = new Object[5];
		objekat[2] = soba.getID();
		objekat[0] = soba.getVrsta();
		objekat[1] = soba.getStanje();
		SobeIzvjestaji izvjestaji = SobeIzvjestaji.getInstance();
		objekat[3] = izvjestaji.vratiBrojNocenja(soba);
		objekat[4] = izvjestaji.vratiPrihod(soba);
		
		
		return objekat;
	}
	
	public Object[][] SveSobeZaTabeluIzvjestaji(LocalDate datumOd, LocalDate datumDo) {
		
		
		SobeIzvjestaji izvjestaji = SobeIzvjestaji.getInstance();
		izvjestaji.updateData(datumOd, datumDo);
		//sad kad je updejtovano
		
		int broj_objekata = izvjestaji.vratiIzvjestajSoba().size();
		Object[][] objekti = new Object[broj_objekata][5];
		
		for (Soba soba : izvjestaji.vratiIzvjestajSoba().keySet()) {
			System.out.println("Soba: " + soba.getID());
			objekti[soba.getID()] = SobauObjekatIzvjestaji(soba);
		}
		
		return objekti;
		
	}
	
	
	//ZA OSOBINE
	public boolean sobaImaOsobine(HashSet<OsobinaSobe> osobine, Soba soba) {
		//System.out.println("USAO U SOBA IMA OSOBINE");
		//System.out.println(osobine.size());
		HashSet<OsobinaSobe> sobaOsobine = soba.getOsobine();
		for (OsobinaSobe osobina : osobine) {
			if (!sobaOsobine.contains(osobina)) {
				//System.out.println("USAO U SOBA IMA OSOBINE OVO NE BI TREBALO DA SE DESI");
				return false;
				
			}
		}
		return true;
	}
	
	public HashSet<TipSobe> vratiTipoveSoba(HashSet<OsobinaSobe> osobine) {
		HashSet<TipSobe> tipovi = new HashSet<TipSobe>();
		for (Soba soba : Sobe.getInstance().vratiListu()) {
			if (sobaImaOsobine(osobine, soba)) {
				tipovi.add(soba.getVrsta());
			}
		}
		return tipovi;
	}
	
	
}
