package fr.siovhb.velostar;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/**
 * To work on unit tests, switch the Test Artifact in the Build Variants view.
 */
public class StationVeloTest {
    @Test
    public void creerStationTest() {
        StationVelo uneStation;
        uneStation = new StationVelo(1, "Villejean", 15, 20);
        assertNotNull(uneStation);
        assertEquals("Villejean", uneStation.getNom());
    }
    @Test
    public void getNbVelosDisponiblesTest() {
        StationVelo uneStation;
        uneStation = new StationVelo(2, "John Kennedy", 20, 25);
        assertNotNull(uneStation);
        assertEquals(25, uneStation.getNbVelosDisponibles());
    }
    @Test
    public void getNbAttachesDisponiblesTest() {
        StationVelo uneStation;
        uneStation = new StationVelo(2, "John Kennedy", 20, 25);
        assertNotNull(uneStation);
        assertEquals(20, uneStation.getNbAttachesDisponibles());
    }
    @Test
    public void toStringTest() {
        StationVelo uneStation;
        uneStation = new StationVelo(2, "John Kennedy", 20, 25);
        assertNotNull(uneStation);
        String texte = uneStation.toString();
        assertEquals("2-John Kennedy-25-20", texte);
    }
    @Test
    public void creerStationAvecLocalisationTest() {
        StationVelo uneStation;
        uneStation = new StationVelo(2, "John Kennedy", 20, 25, -1.702077, 48.111749);
        assertNotNull(uneStation);
        assertEquals(-1.702077, uneStation.getLongitude(), 0);
        assertEquals(48.111749, uneStation.getLatitude(), 0);
    }
}