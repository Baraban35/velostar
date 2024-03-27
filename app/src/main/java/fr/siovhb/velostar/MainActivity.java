package fr.siovhb.velostar;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView listViewStations;
    ArrayList<StationVelo> lesDonnees;
    StationVeloAdapter adaptateur;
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
        this.lesDonnees.add(new StationVelo(0,"Champs libres",15,10,-1.67444,48.10556));
        this.lesDonnees.add(new StationVelo(1,"Marboeuf",15,10,-1.70214,48.11167));
        this.lesDonnees.add(new StationVelo(2,"Pain levé",15,10,-1.65976,48.12351));
        this.lesDonnees.add(new StationVelo(3,"La Poterie",15,10,-1.6596,48.12343));

        // on récupère l'id du composant ListView
        this.listViewStations = (ListView) this.findViewById(R.id.listViewStations);
        // on crée l'adaptateur en lui indiquant l'activité, le layout et la source de données
        this.adaptateur = new StationVeloAdapter(this, R.layout.stationvelo_list_item, this.lesDonnees );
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
            Intent uneIntention;
//            uneIntention=new Intent(Intent.ACTION_VIEW);
//            uneIntention.setData(Uri.parse("https://data.explore.star.fr/page/home/"));
//            uneIntention = new Intent(Intent.ACTION_DIAL);
//            uneIntention.setData(Uri.parse("tel:0671626364"));
//            if (uneIntention.resolveActivity(getPackageManager()) != null) {
//                startActivity(uneIntention);
//            }
//            try {
//                startActivity(uneIntention);
//            }
//            catch (ActivityNotFoundException uneException) {
//                Toast.makeText(MainActivity.this, "Pas de gestionnaire d'appels installé", Toast.LENGTH_LONG);
//            }
//        }
//            try {
//                uneIntention = new Intent(Intent.ACTION_SENDTO);
//                uneIntention.setData(Uri.parse("mailto:"));
//                uneIntention.putExtra(Intent.EXTRA_EMAIL, new String[]{"sio2@lycee-basch.fr"});
//                uneIntention.putExtra(Intent.EXTRA_SUBJECT, "Révisions pour examens");
//                Uri uneUri = Uri.parse("1452");
//                uneIntention.setData(uneUri);
//                startActivity(uneIntention);
//            }
//            catch (ActivityNotFoundException uneException) {
//                Toast.makeText(MainActivity.this, "Pas de gestionnaire d'emails", Toast.LENGTH_LONG);
//            }

            String uriLocation;
            StationVelo laStation;
            laStation = lesDonnees.get(position);
            uriLocation = "geo:" + laStation.getLatitude() + "," + laStation.getLongitude();
            uneIntention = new Intent(Intent.ACTION_VIEW);
            uneIntention.setData(Uri.parse(uriLocation));
            startActivity(uneIntention);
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
    /**
     * Classe interne servant d'adaptateur aux stations de vélo
     */
    private class StationVeloAdapter extends ArrayAdapter<StationVelo> {
        private final Context context;
        private final ArrayList<StationVelo> values;
        private final int resource;

        public StationVeloAdapter(Context context, int resource, ArrayList<StationVelo> values) {
            super(context, resource, values);
            this.resource = resource;
            this.context = context;
            this.values = values;
        }
        @Override
        /**
         * Redéfinit la méthode getView qui construit la vue pour l'élément situé à
         * la position spécifiée
         */
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater inflater;
            View rowView;
            TextView textViewStationNom, textViewStationId, textViewStationNbVelosDispos, textViewStationNbAttachesDispos;
            StationVelo uneStationVelo;

            // demande d'obtention d'un désérialisateur de layout xml,
            // càd un objet qui sait transformer un fichier xml en objet View
            inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            // demande à désérialiser le fichier xml identifié par l'id de ressource en objet View
            // rowView est alors un objet regroupant les vues définies dans le layout d'une ligne
            rowView = inflater.inflate(this.resource, parent, false);
            // récupère chaque widget du layout d'un élément
            textViewStationNom = (TextView) rowView.findViewById(R.id.textViewNom);
            textViewStationId = (TextView) rowView.findViewById(R.id.textViewId);
            textViewStationNbAttachesDispos = (TextView) rowView.findViewById(R.id.textViewNbAttachesDisponibles);
            textViewStationNbVelosDispos = (TextView) rowView.findViewById(R.id.textViewNbVelosDisponibles);

            // affecte le contenu des widgets d'après le contenu de l'élément reçu
            uneStationVelo = values.get(position);
            textViewStationId.setText(String.valueOf(uneStationVelo.getId()));
            textViewStationNom.setText(uneStationVelo.getNom());
            textViewStationNbVelosDispos.setText(String.valueOf(uneStationVelo.getNbVelosDisponibles()));
            textViewStationNbAttachesDispos.setText(String.valueOf(uneStationVelo.getNbAttachesDisponibles()));

            return rowView;
        }
    }
}