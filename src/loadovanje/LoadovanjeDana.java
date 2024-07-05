package loadovanje;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Scanner;

import dostupnost.Dostupnost;
import entiteti.Soba;
import entiteti.Sobarica;
import enumi.OsobinaSobe;
import enumi.Zauzetost;
import izvjestajiLogika.SobariceIzvjestaji;
import projekat.Korisnici;
import projekat.OsobeDostupnost;
import projekat.Sobe;

public class LoadovanjeDana {
	
	private static LoadovanjeDana instance;
	
	private void test3() {
		try {
		      File myObj = new File("sobe2.txt");
		      if (myObj.createNewFile()) {
		        System.out.println("File created: " + myObj.getName());
		      } else {
		        System.out.println("File already exists.");
		      }
		    } catch (IOException e) {
		      System.out.println("An error occurred.");
		      e.printStackTrace();
		    }
	}
	
	private LoadovanjeDana() {

	}
	
	public static LoadovanjeDana getInstance() {
		if (instance == null) {
			instance = new LoadovanjeDana();
		}
		return instance;
	}
	
	public static void writer() {
		try {
			FileWriter myWriter = new FileWriter("sobe2.txt", true);
			myWriter.write("Files in Java might be tricky, but it is fun enough!\n");
			System.out.println("An did not error occurred.");
			myWriter.write("Files in Java might be tricky, but it is fun enough!");
			
			myWriter.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("An error occurred.");
		}
		
		
		
	}
	
	
	
	public static void writeSobu(Soba soba) {
		try {
			String osobine = getInstance().getOsobineString(soba.getOsobine());
			FileWriter myWriter = new FileWriter("sobe.txt", true);
			myWriter.append(soba.getStanje().toString() + "|" + soba.getVrsta().toString() + "|" + soba.getID() +"|" + osobine +  "\n");
			myWriter.close();
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("An error occurred.");
		}
	}

	
	public static void writeSobe() {
		//ocisti prvo
		try {
			FileWriter myWriter = new FileWriter("sobe.txt");
			myWriter.write("");
			myWriter.close();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("An error occurred. tokom ciscenja");
		}
		
		
		
		
		Sobe sobe = Sobe.getInstance();
		ArrayList<Soba> sobeLista = sobe.vratiListu();
		
		for (Soba soba : sobeLista) {
			System.out.println("PROSO SOBU");
            writeSobu(soba);
		
		}
		
	}
	//add main
	
	public static void loadSoba(String soba) {
		System.out.println(soba);
		String[] sobaPodaci = soba.split("\\|");
		System.out.println(sobaPodaci[0]);
		System.out.println(sobaPodaci[1]);
		HashSet<OsobinaSobe> osobine = getInstance().getOsobine(sobaPodaci[3]);
		Sobe sobe = Sobe.getInstance();
		sobe.DodajSobu(EnumiCitanje.citajTipSobe(sobaPodaci[1]), EnumiCitanje.citajZauzetost(sobaPodaci[0]), osobine); // ne obazirem se na ID, trebo bi sam da moze!!!
		
	}
	
	
	public static void loadSobe() {
		
		try {
			File myObj = new File("sobe.txt");
			Scanner myReader = new Scanner(myObj);
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				loadSoba(data);
			}
			myReader.close();
		} catch (FileNotFoundException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
		}
	}
		
	
	
	public static void main(String[] args) {
		 writeSobe();
		
		
	}
	
	//ova sekcija je za pomocna zbog osobina
	private String getOsobineString(HashSet<OsobinaSobe> osobine) {
		String os = "";
		for (OsobinaSobe osobina : osobine) {
			os += "," + osobina.toString();
		}
		
		
		if (os.length() > 0) {
			os = os.substring(1);
		} else {
			os = "nemaOsobina";
		}
		
		
		return os;
	}
	
	
	private HashSet<OsobinaSobe> getOsobine(String osobine) {
		HashSet<OsobinaSobe> os = new HashSet<>();
		if (osobine.equals("nemaOsobina")) {
			return os;
		}
		String[] split = osobine.split(",");
		for (String s : split) {
			os.add(EnumiCitanje.citajOsobinaSobe(s));
		}
		return os;
	}
	
	//ova sekcija je za cuvanje sobarica i datuma njihovog djelovanja!!!!!!!!
	public static void writeSpremanje(Sobarica sobarica, LocalDate datum) {
		try {
			FileWriter myWriter = new FileWriter("spremanja.txt", true);
			myWriter.append(sobarica.getKorisnickoIme() + "|" + datum.toString() + "\n");
			myWriter.close();
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("An error occurred during writing spremanje.");
		}
	}
	
	public static void writeSpremanja() {
		try {
			FileWriter myWriter = new FileWriter("spremanja.txt");
			myWriter.write("");
			myWriter.close();
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("An error occurred during cleaning sobarice.");
		}
		
		
		LinkedHashMap<Sobarica, ArrayList<LocalDate>> izvjestajSobarica = SobariceIzvjestaji.getInstance().getIzvjestajSobarica();
		for (Sobarica sobarica: izvjestajSobarica.keySet()) {

			for (LocalDate datum : izvjestajSobarica.get(sobarica)) {
				writeSpremanje(sobarica, datum);
			}
		}
		
	}
	
	
	//loadovanje sobarica i datuma njihovog djelovanja
	
	public static void loadSpremanje(String spremanje) {
		String[] podaci = spremanje.split("\\|");
		Sobarica sobarica = (Sobarica)  OsobeDostupnost.getInstance().vratiOsobu(podaci[0]); //gdje bijase vrati osobu metoda uopste?????
		
		if (sobarica == null) {
            System.out.println("Nema sobarice");
            return;
        }
		
		LocalDate datum = LocalDate.parse(podaci[1]);
		SobariceIzvjestaji.getInstance().getIzvjestajSobarica().get(sobarica).add(datum); //doda na listu!!!!
	}
	
	public static void loadSpremanja() {
		SobariceIzvjestaji.getInstance().prepareForLoading(); // OCISTI i doda sve trenutno prisutne sobarice
		try {
			File myObj = new File("spremanja.txt");
			Scanner myReader = new Scanner(myObj);
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				loadSpremanje(data);
			}
			myReader.close();
		} catch (FileNotFoundException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
		}
	}
	
}
