package loadovanje;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

import enumi.Dusluge;
import projekat.DodatneUsluge;

public class LoadovanjeUsluga {
	
	private static LoadovanjeUsluga instance;
	
	private LoadovanjeUsluga() {

	}
	
	public static LoadovanjeUsluga getInstance() {
		if (instance == null) {
			instance = new LoadovanjeUsluga();
		}
		return instance;
	}
	
	public void writeUsluge() {
		DodatneUsluge du = DodatneUsluge.getInstance();
		TreeSet<Dusluge> sveUsluge = du.vratiUsluge();
		
		//ocisti prvo
		try {
			FileWriter myWriter = new FileWriter("dodatneusluge.txt");
			myWriter.write("");
			myWriter.close();
		} catch (IOException e) {
			
			e.printStackTrace();
			System.out.println("An error occurred. tokom ciscenja dusluga");
		}
		
		
		for (Dusluge d : sveUsluge) {
			try {
				FileWriter myWriter = new FileWriter("dodatneusluge.txt", true);
				myWriter.append(d + "\n");
				myWriter.close();
				
				
			} catch (IOException e) {
				
				e.printStackTrace();
				System.out.println("An error occurred.");
			}
		}
		
		
	}
	
	
	public void loadUsluge() {
		try {
			File myObj = new File("dodatneusluge.txt");
			Scanner myReader = new Scanner(myObj);
			while (myReader.hasNextLine()) {
				String data = myReader.nextLine();
				Dusluge d = EnumiCitanje.citajDusluge(data);
				DodatneUsluge.getInstance().dodajUslugu(d);
			}
			myReader.close();
		} catch (FileNotFoundException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
		}
	}
	

}
