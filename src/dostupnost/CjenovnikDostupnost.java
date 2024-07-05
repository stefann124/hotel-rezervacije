package dostupnost;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import entiteti.Cjenovnik;
import entiteti.DodatnaUsluga;
import entiteti.ElementCjenovnika;
import entiteti.UslugaTip;
import enumi.Dusluge;
import enumi.TipSobe;
import projekat.Cjenovnici;

public class CjenovnikDostupnost {
	
	private static CjenovnikDostupnost instance = null;

	private CjenovnikDostupnost() {

	}

	public static CjenovnikDostupnost getInstance() {
		if (instance == null) {
			instance = new CjenovnikDostupnost();
		}
		return instance;
	}

	
	public boolean isDate(String s) {
		return s.matches("\\d{4}-\\d{2}-\\d{2}");
	}
	
	public boolean isNumberOrEmpty(String s) {
		return s.matches("\\d*");
	}
	
	public boolean isAcceptable(String pocetniDatum, String krajnjiDatum,String jednokrevetna, String dvokrevetna, String dvokrevetna11, String trokrevetna3,
			String trokrevetna21, String trokrevetna111, String dorucak, String rucak, String vecera, String bazen, String spa) {
		//ako je jedan od ovih false, vrati false, inace vrati true
		boolean acceptable = true;
		if (!isDate(pocetniDatum)) {
			acceptable = false;
		}
		if (!isDate(krajnjiDatum)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(jednokrevetna)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(dvokrevetna)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(dvokrevetna11)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(trokrevetna3)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(trokrevetna21)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(trokrevetna111)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(dorucak)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(rucak)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(vecera)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(bazen)) {
			acceptable = false;
		}
		if (!isNumberOrEmpty(spa)) {
			acceptable = false;
		}
		return acceptable;
	}
	//****
	
	public Object[] cjenovnikUObject(Cjenovnik cjenovnik) {
		
		Object[] cjenovnikObject = new Object[3];
		cjenovnikObject[0] = cjenovnik.getDatePocetak().toString();
		cjenovnikObject[1] = cjenovnik.getDateKraj().toString();
		cjenovnikObject[2] = cjenovnik.getID();
		
		return cjenovnikObject;
		
		
	}
	
	public Object[][] sviCjenovniciUObject(){
		ArrayList<Cjenovnik> cjenovnici = Cjenovnici.getInstance().vratiCjenovnike();
		Object[][] cjenovniciObject = new Object[cjenovnici.size()][3];
		for (int i = 0; i < cjenovnici.size(); i++) {
			cjenovniciObject[i] = cjenovnikUObject(cjenovnici.get(i));
		}
		return cjenovniciObject;
	}
	
	




	public LinkedHashMap<ElementCjenovnika, Integer> vratiCijene(LinkedHashMap<ElementCjenovnika,String> parovi){
		LinkedHashMap<ElementCjenovnika, Integer> cjenovnik = new LinkedHashMap<ElementCjenovnika, Integer>();
		for (ElementCjenovnika usluga : parovi.keySet()) {
			if (parovi.get(usluga).equals("")) {
				//cjenovnik.put(usluga, 0); jer ne zelim da uopste bude dostupno u meniju!!!
			} else {
				cjenovnik.put(usluga, Integer.parseInt(parovi.get(usluga)));
			}
		}
		return cjenovnik; //vraca vrednost koja ce bivati prikljucena cjenovniku
	}
	
	
	public LinkedHashMap<ElementCjenovnika, String> oblikZaCijene(String jednokrevetna, String dvokrevetna, String dvokrevetna11, String trokrevetna3,
			String trokrevetna21, String trokrevetna111, String dorucak, String rucak, String vecera, String bazen, String spa){
		
		// vec je proslo kroz provjeru, tako da sad ide samo pretvaranje u odgovarajuci oblik
		LinkedHashMap<ElementCjenovnika, String> parovi = new LinkedHashMap<ElementCjenovnika, String>();
		parovi.put(new UslugaTip(TipSobe.JEDNOKREVETNA), jednokrevetna);
		parovi.put(new UslugaTip(TipSobe.DVOKREVETNA), dvokrevetna);
		parovi.put(new UslugaTip(TipSobe.DVOKREVETNA11), dvokrevetna11);
		parovi.put(new UslugaTip(TipSobe.TROKREVETNA3), trokrevetna3);
		parovi.put(new UslugaTip(TipSobe.TROKREVETNA21), trokrevetna21);
		parovi.put(new UslugaTip(TipSobe.TROKREVETNA111), trokrevetna111);
		parovi.put(new DodatnaUsluga(Dusluge.DORUCAK), dorucak);
		parovi.put(new DodatnaUsluga(Dusluge.RUCAK), rucak);
		parovi.put(new DodatnaUsluga(Dusluge.VECERA), vecera);
		parovi.put(new DodatnaUsluga(Dusluge.BAZEN), bazen);
		parovi.put(new DodatnaUsluga(Dusluge.SPA_CENTAR), spa);
		
		return parovi;
		
	}
	
// PRAVLJENJE CJENOVNIKA
	public boolean napraviCjenovnik(String pocetniDatum, String krajnjiDatum, String jednokrevetna, String dvokrevetna,
			String dvokrevetna11, String trokrevetna3, String trokrevetna21, String trokrevetna111, String dorucak,
			String rucak, String vecera, String bazen, String spa) {
		if (!isAcceptable(pocetniDatum, krajnjiDatum, jednokrevetna, dvokrevetna, dvokrevetna11, trokrevetna3,
				trokrevetna21, trokrevetna111, dorucak, rucak, vecera, bazen, spa)) {
			return false;
		}
		
		LocalDate pocetak = LocalDate.parse(pocetniDatum);
		LocalDate kraj = LocalDate.parse(krajnjiDatum);
		
		LinkedHashMap<ElementCjenovnika, String> parovi = oblikZaCijene(jednokrevetna, dvokrevetna, dvokrevetna11,
				trokrevetna3, trokrevetna21, trokrevetna111, dorucak, rucak, vecera, bazen, spa);
		
		LinkedHashMap<ElementCjenovnika, Integer> cjenovnikElement = vratiCijene(parovi);
		Cjenovnici.getInstance().dodajCjenovnik(pocetak, kraj, cjenovnikElement);
		
		
		
		return true;
	}
	
	public boolean editujCjenovnik(int ID, String pocetniDatum, String krajnjiDatum, String jednokrevetna,
			String dvokrevetna, String dvokrevetna11, String trokrevetna3, String trokrevetna21, String trokrevetna111,
			String dorucak, String rucak, String vecera, String bazen, String spa) {
		if (!isAcceptable(pocetniDatum, krajnjiDatum, jednokrevetna, dvokrevetna, dvokrevetna11, trokrevetna3,
				trokrevetna21, trokrevetna111, dorucak, rucak, vecera, bazen, spa)) {
			return false;
		}

		Cjenovnici.getInstance().removeCjenovnik(ID);
		
		return napraviCjenovnik(pocetniDatum, krajnjiDatum, jednokrevetna, dvokrevetna, dvokrevetna11, trokrevetna3,
				trokrevetna21, trokrevetna111, dorucak, rucak, vecera, bazen, spa);

		
	}
}
