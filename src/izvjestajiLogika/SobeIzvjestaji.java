package izvjestajiLogika;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import entiteti.Rezervacija;
import entiteti.Soba;
import enumi.TipSobe;
import projekat.Rezervacije;
import projekat.Sobe;


public class SobeIzvjestaji {
	
	private static SobeIzvjestaji instance;
	
	private LinkedHashMap<Soba, LinkedHashMap<String, Integer>> izvjestajSoba = new LinkedHashMap<Soba, LinkedHashMap<String, Integer>>();
	private LinkedHashMap<TipSobe, ArrayList<Integer>> podaciZaChart = new LinkedHashMap<TipSobe, ArrayList<Integer>>();
	
	private SobeIzvjestaji() {

	}
	
	public static SobeIzvjestaji getInstance() {
		if (instance == null) {
			instance = new SobeIzvjestaji();
		}
		return instance;
	}
	
	public void updateData(LocalDate datumOd, LocalDate datumDo) {
		izvjestajSoba.clear();
		dodajSveSobe();
		ArrayList<Rezervacija> rezervacije = Rezervacije.getInstance().vratiRezervacije();
		
		for(Rezervacija rezervacija: rezervacije) {
			if (rezervacija.getSoba() != null) {
				if (rezervacija.getDatumPocetka().compareTo(datumOd) >= 0
						&& rezervacija.getDatumKraja().compareTo(datumDo) <= 0) {
					Soba soba = rezervacija.getSoba();
					if (!izvjestajSoba.containsKey(soba)) {
						LinkedHashMap<String, Integer> podaciSobe = new LinkedHashMap<String, Integer>();
						podaciSobe.put("brojNocenja", 0);
						podaciSobe.put("prihod", 0);
						izvjestajSoba.put(soba, podaciSobe);
					}
					//gore doda sobu ako ne postoji, a sad ce da dodje do updatea podataka
					rezervacijaRelevantData(rezervacija);
				}
			}
		}
	}
	
	private void dodajSveSobe() {
		ArrayList<Soba> sobe = Sobe.getInstance().vratiListu();
		for (Soba soba : sobe) {
			if (!izvjestajSoba.containsKey(soba)) {
				LinkedHashMap<String, Integer> podaciSobe = new LinkedHashMap<String, Integer>();
				podaciSobe.put("brojNocenja", 0);
				podaciSobe.put("prihod", 0);
				izvjestajSoba.put(soba, podaciSobe);
			}
		}
	}
	
		
		public void rezervacijaRelevantData(Rezervacija rezervacija) {
			//broj nocenja tako sto oduzmem datum pocetka od datuma kraja
			int brojNocenja = rezervacija.getDatumPocetka().until(rezervacija.getDatumKraja()).getDays();
			int prihod = rezervacija.getCijena();
			Soba soba = rezervacija.getSoba();
			
			LinkedHashMap<String, Integer> sobaInfo = this.izvjestajSoba.get(soba);
			sobaInfo.put("brojNocenja", sobaInfo.get("brojNocenja") + brojNocenja);
			sobaInfo.put("prihod", sobaInfo.get("prihod") + prihod);
			
		}
		
		
		public LinkedHashMap<Soba, LinkedHashMap<String, Integer>> vratiIzvjestajSoba() {
			return izvjestajSoba;
		}
		
		public void upperUpdateData(String datumOd, String datumDo) {
            LocalDate datumOdDatum = LocalDate.parse(datumOd);
            LocalDate datumDoDatum = LocalDate.parse(datumDo);
            updateData(datumOdDatum, datumDoDatum);
        }
		
		
		public int vratiBrojNocenja(Soba soba) {
			return izvjestajSoba.get(soba).get("brojNocenja");
		}
		
		public int vratiPrihod(Soba soba) {
			return izvjestajSoba.get(soba).get("prihod");
		}
		
		
		//PRIPREMA ZA CHART
		public int prihodVrstePeriod(TipSobe vrsta, LocalDate datumOd, LocalDate datumDo) {
			int prihod = 0;
			ArrayList<Rezervacija> rezervacije = Rezervacije.getInstance().vratiRezervacije();
			
			for (Rezervacija rezervacija : rezervacije) {
				if (rezervacija.getSoba() != null && rezervacija.getSoba().getVrsta().equals(vrsta)) {
					if (rezervacija.getDatumPocetka().compareTo(datumOd) >= 0
							&& rezervacija.getDatumKraja().compareTo(datumDo) <= 0) {
						prihod += rezervacija.getCijena();
						//ovo else je korisno za onaj slucaj samo dio dana kada zelis da uracunas!!!!MOZDA CE KORISTITI POSLIJE
					} else if (rezervacija.getDatumPocetka().compareTo(datumOd) >=0 && rezervacija.getDatumPocetka().compareTo(datumDo) <= 0)
							 { //u ovom slucaju je kraj rezervacije poslije datuma do, pa cu da racunam pare samo do datuma do
						int brojDana = rezervacija.getDatumPocetka().until(datumDo).getDays();
						int cijenaJednogDana = rezervacija.getCijena() / rezervacija.getDatumPocetka().until(rezervacija.getDatumKraja()).getDays();
						prihod += brojDana * cijenaJednogDana;
						System.out.println("EVO EKSTRA DIJELA" +  prihod);
						
					}
				}
			}
			
			return prihod;
		}
		
		
		
		
		
		public LinkedHashMap<TipSobe, ArrayList<Integer>> vratiZaChart(){
			LinkedHashMap<TipSobe, ArrayList<Integer>> podaci = new LinkedHashMap<TipSobe, ArrayList<Integer>>();
            
            for(TipSobe vrsta: TipSobe.values()) {
               //samo dodam keys
            	podaci.put(vrsta, new ArrayList<Integer>());
            }
            
            //za ovaj mjesec, kao i prethodnih 11 mjeseci
			for (int i = 0; i < 12; i++) {
				LocalDate datumOd = LocalDate.now().minusMonths(i).withDayOfMonth(1);
				LocalDate datumDo = LocalDate.now().minusMonths(i)
						.withDayOfMonth(LocalDate.now().minusMonths(i).lengthOfMonth()); //ovo je u sustini zadnji dan mjeseca

				for (TipSobe vrsta : TipSobe.values()) {
					podaci.get(vrsta).add(prihodVrstePeriod(vrsta, datumOd, datumDo));
					System.out.println(prihodVrstePeriod(vrsta,datumOd,datumDo));
				}
			}
			
			invertAllArrays(podaci);
			this.podaciZaChart = podaci;
            
			return podaci;
           
        }
		
		
		//ZA POPRAVLJANJE STO UKLJUCUJE INVERTOVANJE I STVARANJE UKUPNOG PRIHODA
		
		private void invertArrays(ArrayList<Integer> prihodi) {
			int n = prihodi.size();
			for (int i = 0; i < n / 2; i++) {
				int temp = prihodi.get(i);
				prihodi.set(i, prihodi.get(n - i - 1));
				prihodi.set(n - i - 1, temp);
			}
		}
		
		private void invertAllArrays(LinkedHashMap<TipSobe, ArrayList<Integer>> podaci) {
			for (TipSobe vrsta : TipSobe.values()) {
				invertArrays(podaci.get(vrsta));
			}
		}

		public ArrayList<Integer> vratiTotalPrihod() {
			
			ArrayList<Integer> totalPrihod = new ArrayList<Integer>();
			
			for (int i = 0; i < 12; i ++) {
				int prihodZaMjesec = 0;
				for (TipSobe vrsta : TipSobe.values()) {
					prihodZaMjesec += podaciZaChart.get(vrsta).get(i);
				}
				
				totalPrihod.add(prihodZaMjesec);
				
			}
			
			return totalPrihod;
		}
		
	}




