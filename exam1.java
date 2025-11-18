import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.ArrayList;

public class exam1 {

    public static class ETUDIANT{
        private  int Matricule;
        private  String nom;
        private  String prenom;

        public void ETUDIANT(int Matricule,String nom,String prenom){
            this.Matricule=Matricule;
            this.nom=nom;
            this.prenom=prenom;
        }
        public int getMatricule() {
            return Matricule;
        }
        public void setMatricule(int Matricule) {
            this.Matricule = Matricule;
        }
        public String getNom() {
            return nom;
        }
        public void setNom(String nom) {
            this.nom = nom;
        }
        public String getPrenom() {
            return prenom;
        }
        public void setPrenom(String prenom) {
            this.prenom = prenom;
        }


        @Override
        public String toString() {
            return "Matricule : "+this.getMatricule()+" nom : "+this.getNom()+" prenom : "+this.getPrenom();
        }
    }

// classe de gestion

    public static class GESTION{
        private ArrayList<ETUDIANT> etudiant = new ArrayList<>();

        public void AJouter(ETUDIANT individu){
            this.etudiant.add(individu);

        }
        public void Afficher(JTextArea textArea){
            if (this.etudiant.isEmpty()){
                textArea.append("La liste est vide !\n");
            }
            else{
                StringBuilder sb = new StringBuilder();
                    for(ETUDIANT individu : this.etudiant){

                        sb.append(individu.toString()).append("\n");
                    }
                    textArea.setText(sb.toString());
            }

        }
        public void rechercher(int Matricule, JTextArea textArea){
            if (this.etudiant.isEmpty()){
                textArea.setText("La liste est vide !\n");
            }
            else{
                boolean trouver = false;
                StringBuilder sb = new StringBuilder();
                for (ETUDIANT individu2 : this.etudiant){
                    for (ETUDIANT etudiant : etudiant) {
                        if (Matricule){
                            sb.append(etudiant.toString()).append("\n");
                            trouver = true;
                            break;
                        }

                    }
                }
            }
        }
    }

    public static void main(String[] args){
        JFrame fenetre = new JFrame("Fenetre");
        fenetre.setSize(600,400);
         fenetre.setLocationRelativeTo(null);
         //panel title pour le titre
         JPanel panel_titre = new JPanel();
         panel_titre.setBorder(BorderFactory.createEmptyBorder(8,20,0,20));
         JLabel titre = new JLabel("GESTION DES ETUDIANTS D'ENSUP AFRIQUE");
         panel_titre.add(titre);
         fenetre.add(panel_titre, BorderLayout.NORTH);
// panel pour les champs;
        JPanel panel_champs = new JPanel(new GridLayout(3,2,5,2));
        panel_champs.setBorder(BorderFactory.createEmptyBorder(25,5,40,50));
        JLabel Matricule = new JLabel("MATRICULE: ");
        JTextField champs_Matricule  = new JTextField();


        JLabel Nom = new JLabel("NOM: ");
        JTextField champs_nom = new JTextField();

        JLabel Prenom = new JLabel("PRENOM: ");
        JTextField champs_prenom = new JTextField();

        panel_champs.add(Matricule);
        panel_champs.add(champs_Matricule);
        panel_champs.add(Nom);
        panel_champs.add(champs_nom);
        panel_champs.add(Prenom);
        panel_champs.add(champs_prenom);

        fenetre.add(panel_champs,BorderLayout.CENTER);

        // panel_bouton pour les 3 boutons
        JPanel panel_bouton = new JPanel(new GridLayout(1,3,5,2));
        panel_bouton.setBorder(BorderFactory.createEmptyBorder(10,70,50,130));

        JButton ajouter = new JButton("Ajouter");
        JButton afficher = new JButton("Afficher");
        JButton rechercher = new JButton("Rechercher");

        panel_bouton.add(ajouter);
        panel_bouton.add(afficher);
        panel_bouton.add(rechercher);

        fenetre.add(panel_bouton,BorderLayout.SOUTH);

        // panel_affichage
        JPanel panel_affichage = new JPanel(new GridLayout(1,1, 20, 30));
        panel_affichage.setBorder(BorderFactory.createEmptyBorder(27,0,27,10));
        JTextArea zone_texte = new JTextArea(20, 20);



        zone_texte.setEditable(false);

        JScrollPane zone_scroll = new JScrollPane(zone_texte);

        panel_affichage.add(zone_scroll);
        fenetre.add(panel_affichage,BorderLayout.EAST);



         fenetre.setVisible(true);
    }
}
