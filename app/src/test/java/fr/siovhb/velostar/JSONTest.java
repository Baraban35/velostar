package fr.siovhb.velostar;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.nio.file.FileSystems;

public class JSONTest {
    @Test
    public void testLectureStations() throws FileNotFoundException {
        String unResultat, nom;
        int nbStations;
        JSONObject unJsonObject ;
        JSONArray arrayStations ;
        unResultat ="";
        try {
            String filePath = FileSystems.getDefault().getPath("src","test", "java", "fr", "siovhb", "velostar", "VeloStar_LyceeVHB.json").toAbsolutePath().toString();
            System.out.println(filePath);
            // lecture du contenu du fichier contenant le texte au format JSON
            BufferedReader in = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = in.readLine()) != null)
            {
                // Afficher le contenu du fichier, à supprimer si besoin
                System.out.println (line);
                unResultat += line;
            }
            in.close();
            // on suppose par la suite que la chaîne unResultat a été initialisée avec le résultat JSON
            // des 3 stations les plus proches du lycée Basch
            // construction un objet de classe JSONObject à partir du contenu du fichier
            unJsonObject = new JSONObject(unResultat);
            // récupère le nombre total de stations
            nbStations = unJsonObject.getInt("nhits");
            System.out.println("Nombre de stations prévu : " + nbStations);

            // récupère le tableau des stations
            arrayStations = unJsonObject.getJSONArray("records");
            System.out.println("Nombre de stations réel : " + arrayStations.length());
        }
        catch (Exception uneException) {
            System.out.println("JSONTest :Format JSON inattendu\n" + uneException.toString());
        }
    }
}
