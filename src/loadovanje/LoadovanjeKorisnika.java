package loadovanje;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import entiteti.Korisnik;
import entiteti.Osoba;
import entiteti.Radnik;
import projekat.Korisnici;

public class LoadovanjeKorisnika {
	
	
	private static LoadovanjeKorisnika instance = null;
	
	private LoadovanjeKorisnika() {

	}
	
	public static LoadovanjeKorisnika getInstance() {
		if (instance == null) {
			instance = new LoadovanjeKorisnika();
		}
		return instance;
	}
	
	public static void writeOsoba(Osoba osoba) {
		Korisnik korisnik = (Korisnik) osoba;
		
		try {
			FileWriter myWriter = new FileWriter("korisnici.txt", true);
			myWriter.write(korisnik.getIme() + "|" + korisnik.getPrezime() + "|" + korisnik.getPol() + "|" + korisnik.getDate().toString() + 
					"|" + korisnik.getTelefon() + "|" + korisnik.getAdresa() + "|" + korisnik.getKorisnickoIme() + 
					"|" + korisnik.getLozinka() + "|" + korisnik.getVrsta() + "\n");
			myWriter.close();
		} catch (IOException e) {
			
			e.printStackTrace();
			System.out.println("An error occurred. tokom pisanja korisnika");
		}
		
	}
	
	public static void writeRadnik(Osoba osoba) {
		Radnik radnik = (Radnik) osoba;
		
		try {
			FileWriter myWriter = new FileWriter("korisnici.txt", true);
			myWriter.write(radnik.getIme() + "|" + radnik.getPrezime() + "|" + radnik.getPol() + "|"
					+ radnik.getDate().toString() + "|" + radnik.getTelefon() + "|" + radnik.getAdresa() + "|"
					+ radnik.getKorisnickoIme() + "|" + radnik.getLozinka() + "|" + radnik.getVrsta() + "|"
					+ radnik.getStrucnaSprema() + "|" + radnik.getStaz() + "|" + radnik.getPlata() + "\n");
			myWriter.close();
		} catch (IOException e) {
			
			e.printStackTrace();
			System.out.println("An error occurred. tokom pisanja radnika");
		}
	}
	
	public static void writeOsobe() {
		
		Korisnici korisnik = Korisnici.getInstance();
		ArrayList<Osoba> korisnici = korisnik.vratiOsobe();
		
		
		//ocisti prvo
		try {
			FileWriter myWriter = new FileWriter("korisnici.txt");
			myWriter.write("");
			myWriter.close();
		} catch (IOException e) {
			
			e.printStackTrace();
			System.out.println("An error occurred. tokom ciscenja korisnika");
		}
		
		
		
		for (Osoba o : korisnici) {
			if (o instanceof Radnik) {
				writeRadnik(o);
				System.out.println("Radnik");
			} else {
				writeOsoba(o);
				System.out.println("Osoba");
			}
		}
		
	}
	
	
	public static void loadOsoba(String osoba) {
        Korisnici korisnici = Korisnici.getInstance();
        
        String[] split = osoba.split("\\|");
        
        korisnici.dodajKorisnika(split[0], split[1], EnumiCitanje.citajPol(split[2]), LocalDate.parse(split[3]), split[4], split[5], split[6], split[7]);
    }
	
	
	public static void loadRadnik(String radnik) {
		Korisnici korisnici = Korisnici.getInstance();

		String[] split = radnik.split("\\|");
		System.out.println(split[7]);
		korisnici.dodajRadnika(split[0], split[1], EnumiCitanje.citajPol(split[2]), LocalDate.parse(split[3]), split[4],
				split[5], split[6], split[7], split[9], Integer.parseInt(split[10]), Integer.parseInt(split[11]), EnumiCitanje.citajVrstaKorisnika(split[8]));
	}
	
	
	public static void loadOsobe() {
		
		
		
		
		try {
			File myObj = new File("korisnici.txt");
			Scanner myReader = new Scanner(myObj);
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				if (data.split("\\|").length == 9) {
					loadOsoba(data);
				} else {
					loadRadnik(data);
				}
			}
			myReader.close();
		} catch (IOException e) {
			
			e.printStackTrace();
			System.out.println("An error occurred. tokom citanja korisnika");
		}
		
	}
	

}
