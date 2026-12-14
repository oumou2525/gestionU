package com.example.gestionu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String[]> etudiants = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button connexion = findViewById(R.id.btnConnexion);
        Button inscription = findViewById(R.id.btnInscription);
        Button gestion = findViewById(R.id.btnGestion);
        Button recherche = findViewById(R.id.btnRecherche);

        connexion.setOnClickListener(v -> afficherConnexion());
        inscription.setOnClickListener(v -> afficherInscription());
        recherche.setOnClickListener(v -> afficherRecherche());
        gestion.setOnClickListener(v -> afficherGestionEtudiants());
    }

    private void afficherConnexion() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText email = new EditText(this);
        email.setHint("Adresse e-mail");
        layout.addView(email);

        EditText motDePasse = new EditText(this);
        motDePasse.setHint("Mot de passe");
        motDePasse.setInputType(129);
        layout.addView(motDePasse);

        new AlertDialog.Builder(this)
                .setTitle("Connexion")
                .setView(layout)
                .setPositiveButton("Se connecter", (dialog, which) -> {
                    Toast.makeText(this,
                            "Formulaire de connexion rempli",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void afficherInscription() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText nom = new EditText(this);
        nom.setHint("Nom complet");
        layout.addView(nom);

        EditText matricule = new EditText(this);
        matricule.setHint("Matricule");
        layout.addView(matricule);

        EditText filiere = new EditText(this);
        filiere.setHint("Filière");
        layout.addView(filiere);

        new AlertDialog.Builder(this)
                .setTitle("Inscription d'un étudiant")
                .setView(layout)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    String n = nom.getText().toString().trim();
                    String m = matricule.getText().toString().trim();
                    String f = filiere.getText().toString().trim();

                    if (n.isEmpty() || m.isEmpty() || f.isEmpty()) {
                        Toast.makeText(this,
                                "Remplissez tous les champs",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        etudiants.add(new String[]{n, m, f});
                        Toast.makeText(this,
                                "Étudiant inscrit avec succès",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void afficherRecherche() {
        EditText recherche = new EditText(this);
        recherche.setHint("Saisir le matricule");

        new AlertDialog.Builder(this)
                .setTitle("Rechercher un étudiant")
                .setView(recherche)
                .setPositiveButton("Rechercher", (dialog, which) -> {
                    String matricule = recherche.getText().toString().trim();

                    for (String[] etudiant : etudiants) {
                        if (etudiant[1].equalsIgnoreCase(matricule)) {
                            new AlertDialog.Builder(this)
                                    .setTitle("Informations de l'étudiant")
                                    .setMessage(
                                            "Nom : " + etudiant[0] +
                                                    "\nMatricule : " + etudiant[1] +
                                                    "\nFilière : " + etudiant[2])
                                    .setPositiveButton("Fermer", null)
                                    .show();
                            return;
                        }
                    }

                    Toast.makeText(this,
                            "Aucun étudiant trouvé",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void afficherGestionEtudiants() {
        if (etudiants.isEmpty()) {
            Toast.makeText(this, "Aucun étudiant enregistré",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String[] noms = new String[etudiants.size()];

        for (int i = 0; i < etudiants.size(); i++) {
            noms[i] = etudiants.get(i)[0] + " - " + etudiants.get(i)[1];
        }

        new AlertDialog.Builder(this)
                .setTitle("Gérer les étudiants")
                .setItems(noms, (dialog, which) -> afficherActionsEtudiant(which))
                .setNegativeButton("Fermer", null)
                .show();
    }

    private void afficherActionsEtudiant(int position) {
        String[] actions = {"Modifier", "Supprimer"};

        new AlertDialog.Builder(this)
                .setTitle("Que voulez-vous faire ?")
                .setItems(actions, (dialog, which) -> {
                    if (which == 0) {
                        modifierEtudiant(position);
                    } else {
                        supprimerEtudiant(position);
                    }
                })
                .show();
    }
    private void modifierEtudiant(int position) {
        String[] etudiant = etudiants.get(position);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 10);

        EditText nom = new EditText(this);
        nom.setText(etudiant[0]);
        nom.setHint("Nom complet");
        layout.addView(nom);

        EditText matricule = new EditText(this);
        matricule.setText(etudiant[1]);
        matricule.setHint("Matricule");
        layout.addView(matricule);

        EditText filiere = new EditText(this);
        filiere.setText(etudiant[2]);
        filiere.setHint("Filière");
        layout.addView(filiere);

        new AlertDialog.Builder(this)
                .setTitle("Modifier l'étudiant")
                .setView(layout)
                .setPositiveButton("Enregistrer", (dialog, which) -> {
                    if (nom.getText().toString().trim().isEmpty()
                            || matricule.getText().toString().trim().isEmpty()
                            || filiere.getText().toString().trim().isEmpty()) {
                        Toast.makeText(this, "Remplissez tous les champs",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        etudiant[0] = nom.getText().toString().trim();
                        etudiant[1] = matricule.getText().toString().trim();
                        etudiant[2] = filiere.getText().toString().trim();

                        Toast.makeText(this, "Modification réussie",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void supprimerEtudiant(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Supprimer l'étudiant")
                .setMessage("Voulez-vous vraiment supprimer cet étudiant ?")
                .setPositiveButton("Oui", (dialog, which) -> {
                    etudiants.remove(position);
                    Toast.makeText(this, "Étudiant supprimé",
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Non", null)
                .show();
    }
}