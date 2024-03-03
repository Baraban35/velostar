package fr.siovhb.velostar;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listViewStations;
    ArrayList<StationVelo> lesDonnees;
    ArrayAdapter<StationVelo> adaptateur;
    private EditText editTextNom;
    private Button buttonAjouter;

    /**
     * Méthode appelée lors de la création de l'activité
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stationvelos_main);
        initialisations();
    }
    /**
     * Initialise les attributs privés référençant les widgets de l'interface utilisateur
     * Instancie les écouteurs et les affecte sur les objets souhaités
     */
    private void initialisations() {
        // instanciation de la source de données, ici 4 chaînes dans une collection de chaînes
        this.lesDonnees = new ArrayList<StationVelo>();
        this.lesDonnees = new ArrayList<StationVelo>();
        StationVelo uneStation;
        uneStation = new StationVelo(10, "Champs libres", 10, 5);
        this.lesDonnees.add(uneStation);
        uneStation = new StationVelo(20, "Marboeuf", 20, 15);
        this.lesDonnees.add(uneStation);
        uneStation = new StationVelo(30, "Pain levé", 30, 20);
        this.lesDonnees.add(uneStation);
        uneStation = new StationVelo(40, "La Poterie", 40, 25);
        this.lesDonnees.add(uneStation);


        // on récupère l'id du composant ListView
        this.listViewStations = (ListView) this.findViewById(R.id.listViewStations);
        // on crée l'adaptateur en lui indiquant l'activité, le layout et la source de données
        this.adaptateur = new ArrayAdapter<StationVelo>(this, android.R.layout.simple_list_item_1, this.lesDonnees );
        // on associe l'adaptateur au composant ListView
        this.listViewStations.setAdapter(adaptateur);

        // on traite les clics court et long sur les éléments de la liste
        this.listViewStations.setOnItemClickListener(new ItemOnClick());
        this.listViewStations.setOnItemLongClickListener(new ItemOnLongClick());

        // on récupère l'id de la zone d'édition d'un nom de station
        this.editTextNom = (EditText) this.findViewById(R.id.editTextNom);
        this.editTextNom.addTextChangedListener(new TextNomOnChange());

        // on récupère l'id du bouton Ajouter
        this.buttonAjouter = (Button) this.findViewById(R.id.buttonAjouter);
        this.buttonAjouter.setEnabled(false);
        this.buttonAjouter.setOnClickListener(new BoutonAjouterOnClick());
    }

    //region classes écouteurs
    /**
     * Classe interne servant d'écouteur de l'événement click sur un des éléments de la liste
     */
    private class ItemOnClick implements AdapterView.OnItemClickListener{
        public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
            Toast.makeText(MainActivity.this, lesDonnees.get(position).getNom(), Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Classe interne servant d'écouteur de l'événement click sur le bouton Ajouter
     */
    private class BoutonAjouterOnClick implements View.OnClickListener {
        public void onClick(View v) {
            // on récupère le nom de station à partir de la zone editable
            String leNom = editTextNom.getText().toString();
            StationVelo laStation = new StationVelo(0, leNom, 0,0);
            lesDonnees.add(0, laStation); // ajout en début de liste
            // on prévient l'adaptateur que la source de données a changé
            adaptateur.notifyDataSetChanged();
        }
    }
    /**
     * Classe interne servant d'écouteur de l'événement click long sur un des éléments de la liste
     */
    private class ItemOnLongClick implements AdapterView.OnItemLongClickListener {
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int position, long id) {
            lesDonnees.remove(position);
            adaptateur.notifyDataSetChanged();
            return true;
        }
    }
    /**
     * Classe interne servant d'écouteur de l'événement change sur un nouveau nom de station
     */
    private class TextNomOnChange implements TextWatcher {
        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void afterTextChanged(Editable editable) {
            buttonAjouter.setEnabled(editable.toString().length() > 0);
        }
    }

    //endregion
}