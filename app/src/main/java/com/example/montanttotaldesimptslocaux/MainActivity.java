package com.example.montanttotaldesimptslocaux;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Déclaration des éléments de l'interface
    private EditText nomInput, adresseInput, surfaceInput, piecesInput;
    private CheckBox piscineCheckbox;
    private TextView resultView;
    private Button calculButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liaison avec les éléments XML
        nomInput = findViewById(R.id.input_nom);
        adresseInput = findViewById(R.id.input_adresse);
        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);
        resultView = findViewById(R.id.result);
        calculButton = findViewById(R.id.button_calcul);

        // Écouteur du bouton "Calculer" (avec lambda pour éviter l'avertissement)
        calculButton.setOnClickListener(v -> calculerImpot());
    }

    private void calculerImpot() {
        try {
            // Vérification que les champs ne sont pas vides
            if (surfaceInput.getText().toString().isEmpty() ||
                    piecesInput.getText().toString().isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            // Lecture des valeurs saisies
            double surface = Double.parseDouble(surfaceInput.getText().toString());
            int pieces = Integer.parseInt(piecesInput.getText().toString());
            boolean piscine = piscineCheckbox.isChecked();

            // Récupération du nom et de l'adresse
            String nom = nomInput.getText().toString();
            String adresse = adresseInput.getText().toString();

            // Calcul des impôts
            // Formule : (surface * 2) + (pieces * 50) + (piscine ? 100 : 0)
            double impotBase = surface * 2;
            double supplementPieces = pieces * 50;
            double supplementPiscine = piscine ? 100 : 0;
            double total = impotBase + supplementPieces + supplementPiscine;

            // Construction du message de résultat
            StringBuilder resultatMessage = new StringBuilder();
            if (!nom.isEmpty()) {
                resultatMessage.append("Propriétaire : ").append(nom).append("\n");
            }
            if (!adresse.isEmpty()) {
                resultatMessage.append("Adresse : ").append(adresse).append("\n");
            }
            resultatMessage.append("Surface : ").append(surface).append(" m²\n");
            resultatMessage.append("Nombre de pièces : ").append(pieces).append("\n");
            if (piscine) {
                resultatMessage.append("Piscine : Oui\n");
            }
            resultatMessage.append("---\n");
            resultatMessage.append("Impôt total : ").append(total).append(" DH");

            // Affichage du résultat
            resultView.setText(resultatMessage.toString());

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Veuillez saisir des nombres valides", Toast.LENGTH_SHORT).show();
        }
    }
}