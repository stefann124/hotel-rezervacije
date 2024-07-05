package projekat;

import java.util.TreeSet;
import entiteti.*;
import enumi.Dusluge;

public class DodatneUsluge {
	private static DodatneUsluge instance = new DodatneUsluge();
	private static TreeSet<Dusluge> usluge = new TreeSet<Dusluge>();
	
	private DodatneUsluge() {
		
	}
	
	public static DodatneUsluge getInstance() {
		if (instance == null) {
			instance = new DodatneUsluge();
		}
		return instance;
	}
	
	public void dodajUslugu(Dusluge dodata) {
		usluge.add(dodata);
	}
	
	public void izbrisiUslugu(Dusluge dodata) {
		usluge.remove(dodata);
	}
	
	public void ispis() {
		for(Dusluge usluga: usluge ) {
			System.out.println(usluga);
		}
	}

	public boolean sadrziUslugu(Dusluge usluga) {
		if (usluge.contains(usluga)) {
			return true;
		}
		return false;
	}
	
	public TreeSet<Dusluge> vratiUsluge() {
		return usluge;
	}

	public void clearAll() {
		usluge.clear();
		
	}

}


