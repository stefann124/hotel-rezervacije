package loadovanje;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import projekat.Rezervacije;

public class LoadRezervacijaTest {

	@BeforeEach
	void setUp() throws Exception {
		GeneralLoader.loadAll();
		Rezervacije rezervacije = Rezervacije.getInstance();
		rezervacije.clearAll();
	}

    @Test
    public void testLoadRezervacije() {
        LoadRezervacija.loadRezervacije();
    }
}
