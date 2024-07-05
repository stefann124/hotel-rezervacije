package loadovanje;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import entiteti.Rezervacija;
import entiteti.Soba;
import enumi.Dusluge;
import enumi.Status;
import enumi.TipSobe;
import projekat.Rezervacije;
import projekat.Sobe;

public class LoadRezervacija {

	
	private static LoadRezervacija instance = null;
	
	private LoadRezervacija() {

	}
	
	public static LoadRezervacija getInstance() {
		if (instance == null) {
			instance = new LoadRezervacija();
		}
		return instance;
	}
	
	public static void writeRezervacija(Rezervacija rezervacija) {
        try {
            FileWriter myWriter = new FileWriter("rezervacije.txt", true);
            String soba = "null";
            
            Soba sobaObjekt = rezervacija.getSoba();
            if (sobaObjekt != null) {
            	soba = sobaObjekt.getID() + "";
            }
            
            String dusluge = DuslugUString(rezervacija.getUsluge());
            
            myWriter.write(rezervacija.getStatus() + "|" +   rezervacija.getDatumPocetka().toString() + "|" + 
            rezervacija.getDatumKraja().toString() + "|" + rezervacija.getTip() + "|" + soba + "|" + 
            		rezervacija.getKorisnickoIme() + "|" + dusluge + "|" + rezervacija.getCijena() + "|" + rezervacija.getDatumKreacije().toString() +  "\n");
           
            myWriter.close();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            System.out.println("An error occurred. tokom pisanja rezervacije");
        }
    }
		
	public static String DuslugUString(ArrayList<Dusluge> arrayList) {
		String s = "";
		for (Dusluge d : arrayList) {
			s += d + ",";
		}
		
		if (s.length() > 0) {
			s = s.substring(0, s.length() - 1);
		} else {
			s = "nemaRezervacija";
		}
		
		
		return s;
	}
	
	
	public static void writeRezervacije() {
		// ocisti prvo
		try {
			FileWriter myWriter = new FileWriter("rezervacije.txt");
			myWriter.write("");
			myWriter.close();
		} catch (Exception e) {
			
			e.printStackTrace();
			System.out.println("An error occurred. tokom ciscenja rezervacija");
		}
		for (Rezervacija r : Rezervacije.getInstance().vratiRezervacije()) {
			writeRezervacija(r);
		}
	}
	
	
	
	
	public static Soba vratiIspravnuSobu(String soba) {
		if (soba.equals("null")) {
			return null;
		}
		return Sobe.getInstance().getByID(Integer.parseInt(soba));
	}
	
	public static ArrayList<Dusluge> vratiDusluge(String dusluge) {
		ArrayList<Dusluge> duslugeLista = new ArrayList<>();
		if (dusluge.equals("nemaRezervacija")) {
			return duslugeLista;
		}
		String[] split = dusluge.split(",");
		for (String s : split) {
			duslugeLista.add(EnumiCitanje.citajDusluge(s));
		}
		return duslugeLista;
	}
	
	
	public static void loadRezervaciju(String rezervacija) {
		String[] split = rezervacija.split("\\|");
		Status status = EnumiCitanje.citajStatus(split[0]);
		LocalDate pocetak = LocalDate.parse(split[1]);
		LocalDate kraj = LocalDate.parse(split[2]);
		TipSobe tip = EnumiCitanje.citajTipSobe(split[3]);
		Soba soba = vratiIspravnuSobu(split[4]);
		String korisnickoIme = split[5];
		ArrayList<Dusluge> dusluge = vratiDusluge(split[6]);
		int cijena = Integer.parseInt(split[7]);
		LocalDate datumKreacije = LocalDate.parse(split[8]);

		

		Rezervacije.getInstance().addSpecialRezervacija(status, pocetak, kraj, tip, korisnickoIme, dusluge, soba, cijena, datumKreacije);
	}
	
	
	public static void loadRezervacije() {
		try {
			File myObj = new File("rezervacije.txt");
			Scanner myReader = new Scanner(myObj);
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				loadRezervaciju(data);
			}
			myReader.close();
		} catch (Exception e) {
			
			e.printStackTrace();
			System.out.println("An error occurred.");
		}
	}
	
}
