package projekat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import entiteti.*;
import enumi.Dusluge;
import enumi.TipSobe;


public class Cjenovnici {
	private static Cjenovnici instance = new Cjenovnici();
	private static ArrayList<Cjenovnik> cjenovnici = new ArrayList<Cjenovnik>();
	private static int najveciID = 0;
	
	private Cjenovnici() {

	}
	
	public static Cjenovnici getInstance() {
		if(instance == null) {
			instance = new Cjenovnici();
		}
		return instance;
	}
	
	public void dodajCjenovnik() {
		
		Cjenovnik cjenovnik = new Cjenovnik();
		cjenovnik.setID(najveciID);
		najveciID = najveciID + 1;
		cjenovnici.add(cjenovnik);
		
		
	}
	
public void dodajCjenovnik(LocalDate pocetak, LocalDate kraj, LinkedHashMap<ElementCjenovnika, Integer> cijene) {
		
		Cjenovnik cjenovnik = new Cjenovnik();
		cjenovnik.setID(najveciID);
		cjenovnik.setDatePocetak(pocetak);
		cjenovnik.setDateKraj(kraj);
		cjenovnik.setCijeneSve(cijene);
		
		
		najveciID = najveciID + 1;
		cjenovnici.add(cjenovnik);
		
		
	}
	
	
	public Cjenovnik findByID(int ID) {
		for( Cjenovnik cjenovnik: cjenovnici) {
			if(cjenovnik.getID() == ID) {
				return cjenovnik;
			}
			
			
			
		}
		Cjenovnik CjenovnikNemaRez = new Cjenovnik();
		CjenovnikNemaRez.setID(-1);
		return CjenovnikNemaRez;
	}
	
	
	public void addElement(int id, TipSobe tip, int cijena) {
		Cjenovnik izabranCjen = findByID(id);
		izabranCjen.addElement(tip, cijena);
	}
	
	public void addElement(int id, Dusluge usluga, int cijena) {
		Cjenovnik izabranCjen = findByID(id);
		izabranCjen.addElement(usluga, cijena);
	}
	
	public void removeElement(int id, TipSobe tip) {
		Cjenovnik izabranCjen = findByID(id);
		izabranCjen.removeElement(tip);
	}
	
	public void removeElement(int id, Dusluge usluga) {
		Cjenovnik izabranCjen = findByID(id);
		izabranCjen.removeElement(usluga);
	}
	
	
	public void setPrice(int ID, Dusluge usluga, int cijena) {
        Cjenovnik izabranCjen = findByID(ID);
        izabranCjen.setPrice(usluga, cijena);
    }
	
	public void setPrice(int ID, TipSobe tip, int cijena) {
        Cjenovnik izabranCjen = findByID(ID);
        izabranCjen.setPrice(tip, cijena);
    }
	
	public int getPrice(int ID, Dusluge usluga) {
		Cjenovnik izabranCjen = findByID(ID);
		return izabranCjen.getPrice(usluga);
	}
	
	public int getPrice(int ID, TipSobe tip) {
		Cjenovnik izabranCjen = findByID(ID);
		return izabranCjen.getPrice(tip);
	}
	
	public void setDatePocetak(int ID,int godina, int mjesec, int dan) {
		Cjenovnik izabranCjen = findByID(ID);
		izabranCjen.setDatePocetak(godina, mjesec, dan);
	}
	
	public LocalDate getDatePocetak(int ID) {
		Cjenovnik izabranCjen = findByID(ID);
		return izabranCjen.getDatePocetak();
	}
	
	public void setDateKraj(int ID,int godina, int mjesec, int dan) {
		Cjenovnik izabranCjen = findByID(ID);
		izabranCjen.setDateKraj(godina, mjesec, dan);
	}
	
	public LocalDate getDateKraj(int ID) {
		Cjenovnik izabranCjen = findByID(ID);
		return izabranCjen.getDateKraj();
	}
	
	
	public void setID(int ID, int id) {
		Cjenovnik izabranCjen = findByID(ID);
		izabranCjen.setID(id);
		
	}
	
	public int getID(int position) {
		return cjenovnici.get(position).getID();
	}
	
	public void ispis(int ID) {
		Cjenovnik izabranCjen = findByID(ID);
		izabranCjen.ispis();
	}
	
	public void ispisSvega() {
		for(Cjenovnik cjenovnik: cjenovnici) {
			cjenovnik.ispis();
		}
	}
	
	public void removeCjenovnik(int ID) {
		Cjenovnik izabranCjen = findByID(ID);
		cjenovnici.remove(izabranCjen);
	}

	public int izracunajCijenu(TipSobe tip, LocalDate datumPocetka, LocalDate datumKraja, ArrayList<Dusluge> usluge) {
		int cijena = 0;
		
		int ID = -1;
		for (Cjenovnik cjenovnik : cjenovnici) {
			if (datumPocetka.isAfter(cjenovnik.getDatePocetak()) && datumKraja.isBefore(cjenovnik.getDateKraj())) {
				ID = cjenovnik.getID();
				break;
			} // provjeri isto i za jednake datume, tjst ako je pocetni datum jednak ili poslije I ako je krajnji datum jednak ili prije
			else if ((datumPocetka.isEqual(cjenovnik.getDatePocetak()) || datumPocetka.isAfter(cjenovnik.getDatePocetak())) && 
					(datumKraja.isEqual(cjenovnik.getDateKraj())) || datumKraja.isBefore(cjenovnik.getDateKraj())  ) {
				ID = cjenovnik.getID();
				break;
			}
			
		}
		
		if (ID == -1) {
			System.out.println("Nema cjenovnika za taj period");
			return -1;
		}
		
		
		Cjenovnik izabranCjen = findByID(ID);
		cijena = izabranCjen.getPrice(tip);
		System.out.println("Cijena sobe: " + cijena);
		for (Dusluge usluga : usluge) {
			cijena += izabranCjen.getPrice(usluga);
			System.out.println("Cijena sobe: " + cijena);
		}
		System.out.println("Cijena sobe: " + cijena);
		
		int brojDana = (int) (datumKraja.toEpochDay() - datumPocetka.toEpochDay());
		cijena = cijena * brojDana;
		System.out.println("Cijena sobe: " + cijena);
		return cijena;
		
	}

	public ArrayList<Cjenovnik> vratiCjenovnike() {
		
		return this.cjenovnici;
	}
	
	public void clearAll() {
		cjenovnici.clear();
        najveciID = 0;
    }
	

}



