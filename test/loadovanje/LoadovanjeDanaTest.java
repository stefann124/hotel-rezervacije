package loadovanje;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import enumi.Pol;
import enumi.VrstaKorisnika;
import loadovanje.LoadovanjeDana;
import projekat.Korisnici;

public class LoadovanjeDanaTest {
	
	
	private Korisnici korisnici = Korisnici.getInstance();
	
	@BeforeEach
	public void setUp() {
		korisnici.dodajRadnika("Jana", "Janic",Pol.MUSKO, LocalDate.of(1991, 12, 5), "+381", "test@email", "Jana Janic", "abc1", "Faks",
				15,880000, VrstaKorisnika.SOBARICA);
	}

    @Test
    public void testLoadSobe() {
        LoadovanjeDana.loadSobe();
    }

    @Test
    public void testLoadSpremanje() {
        String spremanje = ""; 
        LoadovanjeDana.loadSpremanje(spremanje);
    }

    @Test
    public void testLoadSpremanja() {
        LoadovanjeDana.loadSpremanja();
    }
    
    @AfterEach
	public void ocisti() {
		korisnici.clearAll();
	}
    
}
