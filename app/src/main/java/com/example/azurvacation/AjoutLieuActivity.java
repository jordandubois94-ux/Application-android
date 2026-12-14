package com.example.azurvacation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class AjoutLieuActivity extends AppCompatActivity {

    private EditText etNomLieu;
    private EditText etPays;
    private EditText etVille;
    private EditText etDescription;
    private EditText etNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_ajout_lieu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

// Récupération des composants graphiques depuis le layout XML
        etNomLieu = findViewById(R.id.etNomLieu);
        etPays = findViewById(R.id.etPays);
        etVille = findViewById(R.id.etVille);
        etDescription = findViewById(R.id.etDescription);
        etNote = findViewById(R.id.etNote);

        // Association de l'action de validation au clic sur le bouton
        Button btnValiderLieu = findViewById(R.id.btnValiderLieu);
        btnValiderLieu.setOnClickListener(v -> validerFormulaire());
    }

    //Vérifie que les champs obligatoires sont remplis et affiche un message Toast
    private void validerFormulaire() {

        // Récupération et nettoyage des textes saisis (suppression des espaces inutiles)
        String nom = etNomLieu.getText().toString().trim();
        String pays = etPays.getText().toString().trim();
        String ville = etVille.getText().toString().trim();

        // Vérification des champs obligatoires (nom, pays, ville)
        if (nom.isEmpty() || pays.isEmpty() || ville.isEmpty()) {

            // Affichage d'un message d'erreur si au moins un champ obligatoire est vide
            Toast.makeText(this, R.string.erreur_champs_vides, Toast.LENGTH_SHORT).show();
            return;
        }

        // Affichage d'un message de confirmation si la saisie est valide
        Toast.makeText(this, R.string.confirmation_lieu_ajoute, Toast.LENGTH_SHORT).show();
    }
}