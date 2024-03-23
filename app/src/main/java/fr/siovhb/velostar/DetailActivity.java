package fr.siovhb.velostar;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {
    public static final String STATION_POSITION = "position";
    public static final String STATION_ID = "id";
    public static final String STATION_NOM = "nom";
    public static final String STATION_NBVELOSDISPOS = "nbVelosDispos";
    public static final String STATION_NBATTACHESDISPOS = "nbAttachesDispos";

    private EditText editTextNom, editTextNbVelos;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        initialisations();
    }
    /**
     * Initialise les attributs privés référençant les widgets de l'interface utilisateur
     * Récupère l'intention et les données qui y sont véhiculées
     * Instancie les écouteurs et les affecte sur les objets souhaités
     */
    private void initialisations() {
        Button bouton;
        Intent uneIntention;

        editTextNom = (EditText) findViewById(R.id.editTextNom);
        editTextNbVelos = (EditText) findViewById(R.id.editTextNbVelos);
        bouton = (Button) findViewById(R.id.buttonModifier);

        uneIntention = getIntent();

        editTextNom.setText(uneIntention.getStringExtra(STATION_NOM));
        editTextNbVelos.setText(String.valueOf(uneIntention.getIntExtra(STATION_NBVELOSDISPOS, 0)));
        position = uneIntention.getIntExtra(STATION_POSITION, -1);

        bouton.setOnClickListener(new ButtonModifierListener());
    }
    /**
     * Classe interne servant d'écouteur d'événement click sur le bouton Modifier
     */
    private class ButtonModifierListener implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            Intent uneIntention;
            uneIntention = new Intent(DetailActivity.this, MainActivity.class);
            uneIntention.putExtra(STATION_NOM, editTextNom.getText().toString());
            uneIntention.putExtra(STATION_POSITION, position);
            setResult(RESULT_OK, uneIntention);
            finish();
        }
    }
}