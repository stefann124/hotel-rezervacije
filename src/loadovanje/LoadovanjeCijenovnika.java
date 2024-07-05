package loadovanje;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.LinkedHashMap;

import entiteti.Cjenovnik;
import entiteti.DodatnaUsluga;
import entiteti.ElementCjenovnika;
import entiteti.UslugaTip;
import enumi.Dusluge;
import enumi.TipSobe;
import projekat.Cjenovnici;

public class LoadovanjeCijenovnika {
	
	
	private static LoadovanjeCijenovnika instance = null;
	
	private LoadovanjeCijenovnika() {

	}
	
	public static LoadovanjeCijenovnika getInstance() {
		if (instance == null) {
			instance = new LoadovanjeCijenovnika();
		}
		return instance;
	}
	
	
	public static void writeCijenovnik(Cjenovnik c) {
		try {
            FileWriter myWriter = new FileWriter("cjenovnici.txt", true);
            myWriter.write(c.getDatePocetak().toString()  + "|" +  c.getDateKraj().toString());
            
			for (ElementCjenovnika key : c.getCijeneUniversal().keySet()) { 
				myWriter.write("|" + key.toString() + ":" + c.getCijeneUniversal().get(key));
			}
			
			myWriter.write("\n"); // svaki par sebe zapocinje sa | sto je dobro
            
            myWriter.close();
            
            
        } catch (IOException e) {
            
            e.printStackTrace();
            System.out.println("An error occurred. tokom pisanja POJEDINACNOG CJENOVNIKA");
        }
    
	}
	
	public static void writeCijenovnici() {
		try {
            FileWriter myWriter = new FileWriter("cjenovnici.txt");
            myWriter.write("");
            myWriter.close();
        } catch (IOException e) {
            
            e.printStackTrace();
            System.out.println("An error occurred. tokom ciscenja cjenovnika");
        }
        for(Cjenovnik c : Cjenovnici.getInstance().vratiCjenovnike()) {
            writeCijenovnik(c);
        }
    }

	
	public static void loadCijenovnik(String cijenovnik) {
		String[] split = cijenovnik.split("\\|");
        LocalDate pocetak = LocalDate.parse(split[0]);
        LocalDate kraj = LocalDate.parse(split[1]);
        
        LinkedHashMap<ElementCjenovnika, Integer> cijene = new LinkedHashMap<ElementCjenovnika, Integer>();
        
		for (int i = 2; i < split.length; i++) {
			String[] split2 = split[i].split(":");
			
			System.out.println(split2[0]);
			ElementCjenovnika key = null;
			
			TipSobe tip = EnumiCitanje.citajTipSobe(split2[0]);
			if (tip == null) {
                Dusluge d = EnumiCitanje.citajDusluge(split2[0]);
                 key = new DodatnaUsluga(d);
            } else {
            	key = new UslugaTip(tip);
            }
			
			
			
			
			
			
			
			Integer value = Integer.parseInt(split2[1]);
			cijene.put(key, value);
		}
		
		Cjenovnici.getInstance().dodajCjenovnik(pocetak, kraj, cijene);
        
	}

	
	public static void loadCijenovnici() {
		try {
            java.io.File myObj = new java.io.File("cjenovnici.txt");
            java.util.Scanner myReader = new java.util.Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                loadCijenovnik(data);
            }
            myReader.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    
	}

}
