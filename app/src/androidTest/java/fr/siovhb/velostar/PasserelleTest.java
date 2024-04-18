package fr.siovhb.velostar;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;
import java.util.ArrayList;
/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class PasserelleTest {
    @Test
    public void testGetLesStations() throws Exception {
        ArrayList<StationVelo> lesStations;
        lesStations = Passerelle.getLesStationsVelos();
        assertNotNull(lesStations);
        assertEquals(57, lesStations.size());
        assertEquals("Anatole France", lesStations.get(0).getNom());
        assertEquals(5533, lesStations.get(0).getId());
        assertEquals("Villejean-Université", lesStations.get(56).getNom());
        assertEquals(5552, lesStations.get(56).getId());
    }

}
