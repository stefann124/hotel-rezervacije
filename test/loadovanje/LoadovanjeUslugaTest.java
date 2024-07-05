package loadovanje;

import org.junit.jupiter.api.Test;
import loadovanje.LoadovanjeUsluga;

public class LoadovanjeUslugaTest {

    @Test
    public void testLoadUsluge() {
        LoadovanjeUsluga.getInstance().loadUsluge();
    }
}
