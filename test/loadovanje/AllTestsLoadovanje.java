package loadovanje;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({ EnumiCitanjeTest.class, LoadovanjeCijenovnikaTest.class, LoadovanjeDanaTest.class,
		LoadovanjeKorisnikaTest.class, LoadovanjeUslugaTest.class, LoadRezervacijaTest.class })
public class AllTestsLoadovanje {

}
