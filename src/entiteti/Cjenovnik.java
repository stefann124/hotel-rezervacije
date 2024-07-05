package entiteti;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

import enumi.Dusluge;
import enumi.TipSobe;

public class Cjenovnik {
	
	private LinkedHashMap<ElementCjenovnika, Integer> cijene = new LinkedHashMap<ElementCjenovnika, Integer>();
	LocalDate pocetakVazenja = LocalDate.now();
	LocalDate krajVazenja = LocalDate.now().plusYears(1);
	int ID = 0;
	DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	
	
	
	public Cjenovnik() {
		cijene.put(new UslugaTip(TipSobe.JEDNOKREVETNA), 4400); /* ovako ce da se doda sve kao defaultna vrijednost, pa bih mogo onda da omogucim i kao nspcfn broj stvari se dodaje kao parametar u neku drugu */
		cijene.put(new UslugaTip(TipSobe.DVOKREVETNA), 5800);
		cijene.put(new UslugaTip(TipSobe.DVOKREVETNA11), 5800);
		cijene.put(new UslugaTip(TipSobe.TROKREVETNA3), 7000);
		cijene.put(new UslugaTip(TipSobe.TROKREVETNA21), 6700);
		cijene.put(new UslugaTip(TipSobe.TROKREVETNA111), 6500);
		cijene.put(new DodatnaUsluga(Dusluge.DORUCAK), 250);
		cijene.put(new DodatnaUsluga(Dusluge.RUCAK), 350);
		cijene.put(new DodatnaUsluga(Dusluge.VECERA), 300);
		cijene.put(new DodatnaUsluga(Dusluge.BAZEN), 600);
		cijene.put(new DodatnaUsluga(Dusluge.SPA_CENTAR), 700);
		
		
	}
	
	public void setPrice(TipSobe tip, int cijena) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == tip) {
				par.setValue(cijena);
			}
			
		}
	}
	
	
	public void setPrice(Dusluge usluga, int cijena) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == usluga) {
				par.setValue(cijena);
			}

		}
	}
	
	
	
	public int getPrice(TipSobe tip) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == tip) {
				return par.getValue();
			}
		}
		return -1;
	}
	
	
	public int getPrice(Dusluge usluga) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == usluga) {
				return par.getValue();
			}
		}
		return -1;
	}
	
	public void addElement(TipSobe tip, int cijena) {
		cijene.put(new UslugaTip(tip), cijena);
	}
	
	public void addElement(Dusluge usluga, int cijena) {
		cijene.put(new DodatnaUsluga(usluga), cijena);
	}
	
	
	public void removeElement(TipSobe tip) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == tip) {
				cijene.remove(par.getKey());
				return;
			}
		}
	}
	
	public void removeElement(Dusluge usluga) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == usluga) {
				cijene.remove(par.getKey());
				return;
			}
		}
	}
	
	
	
	
	
	public void setDatePocetak(int godina, int mjesec, int dan) {
		
		pocetakVazenja = LocalDate.of(godina, mjesec, dan);
		
	}
	
	public void setDateKraj(int godina, int mjesec, int dan) {
		
		krajVazenja = LocalDate.of(godina, mjesec, dan);
		
	}
	
	public LocalDate getDatePocetak() {
		return pocetakVazenja;
	}
	
	public LocalDate getDateKraj() {
		return krajVazenja;
	}
	
	public void setID(int id) {
		this.ID = id;
	}
	
	public int getID() {
		return this.ID;
	}
	
	public void ispis() {
		String pocetakForm = pocetakVazenja.format(formater);
		String krajForm = krajVazenja.format(formater);
		
		System.out.println("Pocetak vazenja:" + pocetakForm);
		System.out.println("Kraj vazenja:" + krajForm);
		System.out.println("ID je: " + this.ID);
		
		for (Map.Entry<ElementCjenovnika, Integer> par: cijene.entrySet()) {
			
			System.out.println(par.getKey() + ": " + par.getValue() + " din.");
			
		}
	}

	public void setDatePocetak(LocalDate pocetak) {
		this.pocetakVazenja = pocetak;
    }
		
	public void setDateKraj(LocalDate kraj) {
		this.krajVazenja = kraj;
    
	}
	
	public void setCijeneSve(LinkedHashMap<ElementCjenovnika, Integer> cijene) {
		this.cijene = cijene;
    }

	public LinkedHashMap<ElementCjenovnika, Integer> getCijene() {
		return cijene;
    
	}
	
	//EKSTRA METODA ZA DOSTUPNOST
	public boolean contains(TipSobe tip) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == tip) {
				return true;
			}
		}
		return false;
	}
	
	public boolean contains(Dusluge usluga) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == usluga) {
				return true;
			}
		}
		return false;
	}
	
	public int getPriceUniversal(TipSobe tip) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
            if (par.getKey().vratiVrednost() == tip) {
                return par.getValue();
            }
        }
        return -1;
    }
	
	public int getPriceUniversal(Dusluge usluga) {
		for (Map.Entry<ElementCjenovnika, Integer> par : cijene.entrySet()) {
			if (par.getKey().vratiVrednost() == usluga) {
				return par.getValue();
			}
		}
		return -1;
	}
	
	public LinkedHashMap<ElementCjenovnika, Integer> getCijeneUniversal() {
		return cijene;
	}
	
}