package izvjestajiLogika;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;

import dostupnost.Dostupnost;
import entiteti.Osoba;
import entiteti.Sobarica;
import projekat.Korisnici;

public class SobariceIzvjestaji {
	
	private static SobariceIzvjestaji instance;
	private LinkedHashMap<Sobarica, ArrayList<LocalDate>> izvjestajSobarica = new LinkedHashMap<Sobarica, ArrayList<LocalDate>>();
	//dakle pri update-u podataka ce ova lista pravilno biti inicijalizovana
	//  pri koriscenju ce svakako uvijek biti aktiviran fix
	
	
	private SobariceIzvjestaji() {

	}
	
	public static SobariceIzvjestaji getInstance() {
		if (instance == null) {
			instance = new SobariceIzvjestaji();
		}
		return instance;
	}
	
	public LinkedHashMap<Sobarica, ArrayList<LocalDate>> getIzvjestajSobarica() {
		return izvjestajSobarica;
	}
	
	public Set<Sobarica> getSobarice() {
		return izvjestajSobarica.keySet();
	}
	
	//bice pozvano u glavnoj, samo da bi svaka sobarica bila tu!
	public void fixMissingSobarice() {
		for (Osoba osoba : Korisnici.getInstance().vratiOsobe()) {
			if (osoba instanceof Sobarica) {
				if (!izvjestajSobarica.containsKey((Sobarica) osoba)) {
					izvjestajSobarica.put((Sobarica) osoba, new ArrayList<LocalDate>());
				}
			}
		}
	}
	
	
	public void sobaOciscena() {
		Osoba osoba = Dostupnost.getInstance().getCurrentLogin();
		if (osoba instanceof Sobarica) {
			if (izvjestajSobarica.containsKey((Sobarica) osoba)) {
				izvjestajSobarica.get((Sobarica) osoba).add(LocalDate.now());
			} else {
				ArrayList<LocalDate> lista = new ArrayList<LocalDate>();
				lista.add(LocalDate.now());
				izvjestajSobarica.put((Sobarica) osoba, lista);
			}
		}
	}
	
	public int brojCiscenja(Sobarica sobarica, LocalDate datumOd, LocalDate datumDo) {
		
		if (izvjestajSobarica.containsKey(sobarica)) {
            int broj = 0;
            for (LocalDate datum : izvjestajSobarica.get(sobarica)) {
                if (datum.compareTo(datumOd) >= 0 && datum.compareTo(datumDo) <= 0) {
                    broj++;
                }
            }
            return broj;
        }
        return 0;
    }
	
	
	public LinkedHashMap<Sobarica, Integer> vratiPotpunuListu(LocalDate datumOd, LocalDate datumDo) {
		//ovo treba jer u slucaju dodavanja novih radnika, moguce je da dodata sobarica nije u mdjvrmnu nista uradlia
		//ovako osiguravam da ce biti tu sa 0, inace kad uradi nesto automatski je dodata ako vec nije bila tu
		fixMissingSobarice();
		
		LinkedHashMap<Sobarica, Integer> lista = new LinkedHashMap<Sobarica, Integer>();
		for (Sobarica sobarica : izvjestajSobarica.keySet()) {
			lista.put(sobarica, brojCiscenja(sobarica, datumOd, datumDo));
		}
		return lista;
	}
	
	
		
	
	public void prepareForLoading() {
		izvjestajSobarica.clear();
		fixMissingSobarice();
    
	}
	

}
