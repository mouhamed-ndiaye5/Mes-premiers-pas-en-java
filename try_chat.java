import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class try_chat extends JFrame {

    public static void main(String[] args) {

        // Fenêtre principale
        JFrame fenetre = new JFrame("Gestion d'un carnet d'étudiants");
        fenetre.setSize(800, 500);
        fenetre.setLocationRelativeTo(null);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLayout(new BorderLayout(10,10));

        // ===== 1. Titre =====
        JLabel titre = new JLabel("Gestion du carnet d'étudiant - TOTek Développement", JLabel.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 16));
        fenetre.add(titre, BorderLayout.NORTH);

        // ===== 2. Panel central : formulaire + message =====
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BorderLayout(0,10));

        // Formulaire
        JPanel formulaire = new JPanel(new GridLayout(4, 2, 5, 5));
        formulaire.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel matriculeLabel = new JLabel("Matricule :");
        JTextField champMatricule = new JTextField();

        JLabel nomLabel = new JLabel("Nom :");
        JTextField champNom = new JTextField();

        JLabel prenomLabel = new JLabel("Prénom :");
        JTextField champPrenom = new JTextField();

        JLabel filiereLabel = new JLabel("Filière :");
        JTextField champFiliere = new JTextField();

        formulaire.add(matriculeLabel);
        formulaire.add(champMatricule);
        formulaire.add(nomLabel);
        formulaire.add(champNom);
        formulaire.add(prenomLabel);
        formulaire.add(champPrenom);
        formulaire.add(filiereLabel);
        formulaire.add(champFiliere);

        // Message d'erreur ou info
        JLabel espaceMessage = new JLabel("");
        espaceMessage.setForeground(Color.RED);
        espaceMessage.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        // Ajouter formulaire + message dans panelCentral
        panelCentral.add(formulaire, BorderLayout.CENTER);
        panelCentral.add(espaceMessage, BorderLayout.SOUTH);

        fenetre.add(panelCentral, BorderLayout.CENTER);

        // ===== 3. Boutons =====
        JPanel panelBoutons = new JPanel(new GridLayout(1, 3, 10, 0));
        panelBoutons.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        JButton ajouterBtn = new JButton("Ajouter");
        JButton afficherBtn = new JButton("Afficher");
        JButton rechercherBtn = new JButton("Rechercher");

        panelBoutons.add(ajouterBtn);
        panelBoutons.add(afficherBtn);
        panelBoutons.add(rechercherBtn);

        fenetre.add(panelBoutons, BorderLayout.SOUTH);

        // ===== 4. Zone d'affichage (JTextArea avec JScrollPane) =====
        JTextArea textarea = new JTextArea();
        textarea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textarea);
        scrollPane.setPreferredSize(new Dimension(250, 0)); // largeur fixe
        fenetre.add(scrollPane, BorderLayout.EAST);

        // ===== 5. Gestion des étudiants =====
        ArrayList<Etudiant> listeEtudiants = new ArrayList<>();

        ajouterBtn.addActionListener(e -> {
            String matricule = champMatricule.getText().trim();
            String nom = champNom.getText().trim();
            String prenom = champPrenom.getText().trim();
            String filiere = champFiliere.getText().trim();

            if (matricule.isEmpty() || nom.isEmpty() || prenom.isEmpty() || filiere.isEmpty()) {
                espaceMessage.setText("Tous les champs doivent être remplis !");
            } else {
                Etudiant etu = new Etudiant(matricule, nom, prenom, filiere);
                listeEtudiants.add(etu);
                espaceMessage.setForeground(Color.GREEN);
                espaceMessage.setText("Étudiant ajouté avec succès !");
                champMatricule.setText("");
                champNom.setText("");
                champPrenom.setText("");
                champFiliere.setText("");
            }
        });

        afficherBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for (Etudiant etu : listeEtudiants) {
                sb.append(etu).append("\n");
            }
            textarea.setText(sb.toString());
        });

        rechercherBtn.addActionListener(e -> {
            String matricule = champMatricule.getText().trim();
            boolean trouve = false;
            for (Etudiant etu : listeEtudiants) {
                if (etu.getMatricule().equalsIgnoreCase(matricule)) {
                    espaceMessage.setForeground(Color.BLUE);
                    espaceMessage.setText("Étudiant trouvé : " + etu);
                    trouve = true;
                    break;
                }
            }
            if (!trouve) {
                espaceMessage.setForeground(Color.RED);
                espaceMessage.setText("Aucun étudiant trouvé avec ce matricule !");
            }
        });

        // ===== 6. Afficher la fenêtre =====
        fenetre.setVisible(true);
    }

    // ===== Classe Etudiant =====
    static class Etudiant {
        private String matricule;
        private String nom;
        private String prenom;
        private String filiere;

        public Etudiant(String matricule, String nom, String prenom, String filiere) {
            this.matricule = matricule;
            this.nom = nom;
            this.prenom = prenom;
            this.filiere = filiere;
        }

        public String getMatricule() { return matricule; }
        public String getNom() { return nom; }
        public String getPrenom() { return prenom; }
        public String getFiliere() { return filiere; }

        @Override
        public String toString() {
            return "Matricule: " + matricule + ", Nom: " + nom + ", Prénom: " + prenom + ", Filière: " + filiere;
        }
    }
}

