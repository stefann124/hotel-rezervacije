package projekat;

import java.util.ArrayList;
import java.util.HashSet;

import entiteti.Soba;
import enumi.*;

public class Sobe {
	
	private static Sobe instance = new Sobe();
	private static ArrayList<Soba> ListaSoba = new ArrayList<Soba>();
	
	public static Sobe getInstance() {
		if (instance == null) {
			instance = new Sobe();
		}
		return instance;
	}
	
	private Sobe() {
		
	}
	
	public void DodajSobu(TipSobe vrsta, Zauzetost stanje, HashSet<OsobinaSobe> osobine) {
		Soba novaSoba = new Soba(vrsta,stanje);
		novaSoba.setOsobine(osobine);
		novaSoba.setID(uniqueID());
		ListaSoba.add(novaSoba);
		
	}
	
	public void DodajSobu(TipSobe vrsta, Zauzetost stanje) {
		Soba novaSoba = new Soba(vrsta,stanje);
		novaSoba.setID(uniqueID());
		ListaSoba.add(novaSoba);
		
	}
	
	public void DodajSobu(TipSobe vrsta) {
		Soba novaSoba = new Soba(vrsta);
		novaSoba.setID(uniqueID());
		ListaSoba.add(novaSoba);
	}
	
	public void MakniSobu(TipSobe vrsta, Zauzetost stanje) {
		int index = -1;
		for(Soba soba: ListaSoba) {
			if( soba.getVrsta() == vrsta && soba.getStanje() == stanje) {
				index = ListaSoba.indexOf(soba);
				break;
			}
		}
		
		if(index == -1) {
			System.out.println("Ne postoji takva soba");
			return;
		}
		
		ListaSoba.remove(index);
		
	}
	
	public void MakniSobu(TipSobe vrsta) {
		int index = -1;
		for(Soba soba: ListaSoba) {
			if( soba.getVrsta() == vrsta) {
				index = ListaSoba.indexOf(soba);
				break;
			}
		}
		
		if(index == -1) {
			System.out.println("Ne postoji takva soba");
			return;
		}
		
		ListaSoba.remove(index);
		
	}
	
	public void MakniSobuID(int ID) {
		int index = -1;
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				index = ListaSoba.indexOf(soba);
				break;
			}
		}

		if (index == -1) {
			System.out.println("Ne postoji takva soba");
			return;
		}

		ListaSoba.remove(index);

	}
	
	public void PromjeniSobuID(int ID, TipSobe vrstaNova) {
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				soba.setVrsta(vrstaNova);
				return;
			}
		}

		System.out.println("Takva soba nije pronadjena");
		return;

	}
	
	public void PromjeniSobu(TipSobe vrstaT,TipSobe vrstaNova ) {
		for(Soba soba: ListaSoba) {
			if( soba.getVrsta() == vrstaT) {
				soba.setVrsta(vrstaNova);
				return;
			}
		}
		
		System.out.println("Takva soba nije pronadjena");
		return;
		
	}
	
	public void ispisSoba() {
		
		for(Soba soba: ListaSoba) {
			System.out.println("Soba postoji i ona je: " + soba.getVrsta());
		}
		
	}
	
	public ArrayList<Soba> vratiListu() {
		return Sobe.ListaSoba;
	}
	
	public int uniqueID() {
		int id = 0;
		for (Soba soba : ListaSoba) {
			if (soba.getID() >= id) {
				id = soba.getID() + 1;
			}
		}
		return id;
	}
	
	public TipSobe getVrsta(int ID) {
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				
				return soba.getVrsta();
			}
		}
		return null;
	}
	
	public void setVrsta(int ID, TipSobe vrsta) {
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				
				soba.setVrsta(vrsta);
			}
		}
	
	}
	
	public Zauzetost getStanje(int ID) {
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				
				return soba.getStanje();
			}
		}
		return null;
	}
	
	public void setStanje(int ID, Zauzetost stanje) {
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				
				soba.setStanje(stanje);
			}
		}
		
	}
	
	public Soba getByID(int ID) {
		for (Soba soba : ListaSoba) {
			if (soba.getID() == ID) {
				
				return soba;
			}
		}
		return null;
	
	
	}

	public void removeSoba(int id) {
		for (Soba soba : ListaSoba) {
            if (soba.getID() == id) {
                ListaSoba.remove(soba);
                return;
            }
        }
    }
		
	public void clearAll() {
		ListaSoba.clear();
	}
	
}







