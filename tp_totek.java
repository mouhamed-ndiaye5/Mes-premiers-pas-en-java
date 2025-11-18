import java.awt.GridLayout;
import java.awt.event.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.ArrayList;
public class tp_totek {
    // les clesses
    public static class Etudiant{
        // attributs privés
     private String matricule ;
     private String nom ;
     private String prenom ;
     private String filiere;
     // constructeur
        public  Etudiant(String matricule, String nom, String prenom, String filiere){
            this.matricule = matricule;
            this.nom = nom;
            this.prenom = prenom;
            this.filiere = filiere;
        }
        // getters setters matricule
        public String getMatricule() {
        return this.matricule;
        }
        public void setMatricule(String matricule) {
            this.matricule = matricule;
        }
        // getters setters nom
        public String getNom() {
            return this.nom;
        }
        public void setNom(String nom) {
            this.nom = nom;
        }
        // getters setters prenom
        public String getPrenom() {
            return this.prenom;
        }
        public void setPrenom(String prenom) {
            this.prenom = prenom;
        }
        // getters setters filiere
        public String getFiliere() {
            return this.filiere;
        }
        public void setFiliere(String filiere) {
            this.filiere = filiere;
        }
        // methode to string
        @Override
        public String toString() {
            return "Matricule : " + this.matricule +
                    ", Nom : " + this.nom +
                    ", Prenom : " + this.prenom +
                    ", Filiere : " + this.filiere;
        }


    }


    // la classe principale
    public static class Classe_principale{
        private ArrayList<Etudiant> Etudiants = new ArrayList<>();
        // methode pour ajouter
void Ajouter( Etudiant etudiant ){

   this.Etudiants.add(etudiant);
   String Message = "INFORMATION REQUISES AVEC SUCCÉES";

}
// methode pour afficher
void Afficher( JTextArea zone_texte){

        if(Etudiants.isEmpty()){
            zone_texte.setText("La liste des etudiants est vide");
        } else {
            StringBuilder phrase_complet = new StringBuilder();
        for (Etudiant etudiant : Etudiants){

            phrase_complet.append(etudiant.toString()).append("\n");

        }
            zone_texte.setText(phrase_complet.toString());

        }


}
// methode pour rechercher
void Rechercher( String Matricule, JLabel message, JTextArea zone_texte ){
if (Etudiants.isEmpty()){
    message.setText("La liste des etudiants est vide");
}
        boolean trouver = false;
StringBuilder recherches = new StringBuilder();
        for (Etudiant etudiant : Etudiants) {
            if (Matricule.equalsIgnoreCase(etudiant.getMatricule())) {
                recherches.append(etudiant.toString()).append("\n");
                 message.setText( "Recherche executée avec succées");
                trouver = true;
                break;

            }

        }
    zone_texte.setText(recherches.toString());
        if(!trouver){
           message.setText("Cet Etudiant de Matricule "+Matricule+" n'existe pas !");
        }

}

    }


public static void main(String[] args) {
    // fenetre avec formulaire

    JFrame fenetre = new JFrame("Gestion d'un carnet d'etudiants"); 
   
    fenetre.setSize(640, 420);
    fenetre.setLocationRelativeTo(null);
JPanel titre = new JPanel( new GridLayout(2,1,100,15 ));
titre.setBorder(BorderFactory.createEmptyBorder(2,150,2,20));
JLabel text = new JLabel("Gestion du carnet d'étudiant - TOTek Developpement");
titre.add(text);

    JPanel espace = new JPanel(new GridLayout(4, 2, 5, 14));
 espace.setBorder(BorderFactory.createEmptyBorder(5, 20, 30, 30));
        JLabel matricule = new JLabel("Matricule : ");
        JTextField champ_matricule = new JTextField();

       JLabel nom = new JLabel("Nom : ");
 JTextField champ_nom = new JTextField();

       JLabel prenom = new JLabel("Prenom : ");
       JTextField champ_prenom = new JTextField();

       JLabel filiere = new JLabel("Filiere : ");
       JTextField champ_filiere = new JTextField();

      


       espace.add(matricule);
       espace.add(champ_matricule);

       espace.add(nom);
       espace.add(champ_nom);

       espace.add(prenom);
       espace.add(champ_prenom);

       espace.add(filiere);
       espace.add(champ_filiere);






JPanel panel_bouton = new JPanel(new GridLayout(1, 3, 5, 10));
       panel_bouton.setBorder(BorderFactory.createEmptyBorder(0, 50, 20, 250));
        JButton ajouter = new JButton("Ajouter");
       JButton afficher = new JButton("Afficher");
       JButton rechercher = new JButton("Rechercher");

       panel_bouton.add(ajouter);
       panel_bouton.add(afficher);
       panel_bouton.add(rechercher);
    fenetre.add(espace);
       fenetre.add(panel_bouton, BorderLayout.SOUTH);



    JLabel Message = new JLabel("");
titre.add(Message);
       JPanel affichage = new JPanel(new GridLayout(1, 1, 25, 225));
affichage.setBorder(BorderFactory.createEmptyBorder(80, 0, 80, 10));


JTextArea textarea = new JTextArea(20, 20);
    textarea.setEditable(false);
    JScrollPane scrollPane = new JScrollPane(textarea);
affichage.add(scrollPane, BorderLayout.CENTER);
fenetre.add(affichage, BorderLayout.EAST);


// la gestion des classes
    Classe_principale Gestion = new Classe_principale();
    // ajouter un etudiant


    ajouter.addActionListener(event -> {
        // affectation des variables
        String Matricule = champ_matricule.getText();
        String Nom = champ_nom.getText();
        String Prenom = champ_prenom.getText();
        String Filiere = champ_filiere.getText();
        if (Matricule.isEmpty() || Nom.isEmpty() || Prenom.isEmpty() || Filiere.isEmpty()) {
            Message.setText("Aucun Champs ne doit etre vide! Veuillez remplir tous les champs");
        }else{
            Etudiant ETUDIANT = new Etudiant(Matricule, Nom, Prenom, Filiere);
            Gestion.Ajouter(ETUDIANT);
            Message.setText("Les informations ont bien été enregistrées");
champ_matricule.setText("");
champ_nom.setText("");
champ_prenom.setText("");
champ_filiere.setText("");
        }

    });


    // afficher les etudiants
    afficher.addActionListener(event -> {
        Gestion.Afficher(textarea);
    });

    rechercher.addActionListener(event -> {
        String Matricule = champ_matricule.getText();
        Gestion.Rechercher(Matricule, Message, textarea);

    });


    fenetre.add(titre,BorderLayout.NORTH);
        fenetre.setVisible(true);
}
}
