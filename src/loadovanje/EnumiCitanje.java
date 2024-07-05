package loadovanje;

import enumi.Dusluge;
import enumi.OsobinaSobe;
import enumi.Pol;
import enumi.Status;
import enumi.TipSobe;
import enumi.VrstaKorisnika;
import enumi.Zauzetost;

public class EnumiCitanje {
	
	public static Zauzetost citajZauzetost(String s) {
		switch (s) {
		case "SLOBODNA":
			return Zauzetost.SLOBODNA;
		case "ZAUZETO":
			return Zauzetost.ZAUZETO;
		case "SPREMANJE":
			return Zauzetost.SPREMANJE;
		default:
			System.out.println("Nije dobro ucitana zauzetost !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			return null;
		}
	}
	
	public static TipSobe citajTipSobe(String s) {
		switch (s) {
		case "Jednokrevetna(1)":
			return TipSobe.JEDNOKREVETNA;
		case "Dvokrevetna(2)":
			return TipSobe.DVOKREVETNA;
		case "Dvokrevetna(1+1)":
			return TipSobe.DVOKREVETNA11;
		case "Trokrevetna(3)":
			return TipSobe.TROKREVETNA3;
		case "Trokrevetna(2+1)":
			return TipSobe.TROKREVETNA21;
		case "Trokrevetna(1+1+1)":
			return TipSobe.TROKREVETNA111;
		default:
			System.out.println("Nije dobro ucitan tip sobe !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			return null;
		}
	}
	
	
	public static Pol citajPol(String s) {
		switch (s) {
        case "MUSKO":
            return Pol.MUSKO;
        case "ZENSKO":
            return Pol.ZENSKO;
        default:
        	System.out.println("Nije dobro ucitan pol !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            return null;
            
        }
    }
	
	public static Status citajStatus(String s) {
		switch (s) {
		case "NA_CEKANJU":
			return Status.NA_CEKANJU;
		case "POTVRDJENA":
			return Status.POTVRDJENA;
		case "ODBIJENA":
			return Status.ODBIJENA;
		case "OTKAZANA":
			return Status.OTKAZANA;
			
		default:
			System.out.println("Nije dobro ucitana rezervacija !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			return null;
		}
	}
	
	public static Dusluge citajDusluge(String s) {
		switch (s) {
		case "DORUCAK":
			return Dusluge.DORUCAK;
		case "RUCAK":
			return Dusluge.RUCAK;
		case "VECERA":
			return Dusluge.VECERA;
		case "BAZEN":
			return Dusluge.BAZEN;
		case "SPA_CENTAR":
			return Dusluge.SPA_CENTAR;
		default:
			System.out.println("Nije dobro ucitana dodatna usluga !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			return null;
		}
	}
	
	public static VrstaKorisnika citajVrstaKorisnika(String s) {
		switch (s) {
		case "GOST":
			return VrstaKorisnika.GOST;
		case "RECEPCIONER":
			return VrstaKorisnika.RECEPCIONER;
		case "ADMINISTRATOR":
			return VrstaKorisnika.ADMINISTRATOR;
		case "SOBARICA":
			return VrstaKorisnika.SOBARICA;
		default:
			System.out.println("Nije dobro ucitana vrsta korisnika !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			return null;
		}
	}
	
	public static OsobinaSobe citajOsobinaSobe(String s) {
		switch (s) {
		case "TV":
			return OsobinaSobe.TV;
		case "KLIMA_UREDJAJ":
			return OsobinaSobe.KLIMA_UREDJAJ;
		case "BALKON":
			return OsobinaSobe.BALKON;
		case "PUSACKA_SOBA":
			return OsobinaSobe.PUSACKA_SOBA;
		case "NEPUSACKA_SOBA":
			return OsobinaSobe.NEPUSACKA_SOBA;
		case "nemaOsobina":
			 //ne bi trebalo nikad da se desi
			System.out.println("Nije trebalo da se desi");
			return null;
		
		default:
			System.out.println(
					"Nije dobro ucitana osobina sobe !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			return null;
		}
	}
	

}
