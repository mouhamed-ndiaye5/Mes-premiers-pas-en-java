import java.util.ArrayList;

public class try_class {
    public static class ETUDIANT{
        private String nom ;
        private String prenom;
        private int age;
        public ETUDIANT(String nom, String prenom, int age){
            this.nom = nom;
            this.prenom= prenom;
            this.age=age;
        }
       public String getNom() {
            return this.nom;
       }
        public String getPrenom() {
            return this.prenom;
        }
        public int getAge() {
            return this.age;
        }
        public void setNom(String nom){
            this.nom = nom;
        }
        public void setPrenom(String prenom){
            this.prenom = prenom;
        }
        public void setAge(int age){
            this.age = age;
        }
        public String toString() {
            return "Nom: " + nom + ", Prénom: " + prenom + ", Âge: " + age;
        }
    }
    public static class gerance{
        private ArrayList<ETUDIANT> ETUDIANTS = new ArrayList<>();
        public void Ajouter(ETUDIANT etudiant){
            ETUDIANTS.add(etudiant);
            System.out.println("Ajout etudiant avec succes ");
        }
        public void Recherche(ETUDIANT etudiant){
            if (ETUDIANTS.isEmpty()){
                System.out.println("La liste des etudiants est vide");
            }else{

                for(ETUDIANT etu : ETUDIANTS){
                    if (etudiant.getPrenom().equals(etu.getPrenom())){
                        System.out.println("CET ETUDIANT "+etudiant.getNom()+ " existe dans la liste");
                    } else{
                        System.out.println("CET ETUDIANT "+etudiant.getNom()+ " n'existe pas dans la liste");
                    }
                }
            }
        }
        public void supprimer(ETUDIANT etudiant){
            if (ETUDIANTS.isEmpty()){
                System.out.println("La liste des etudiants est vide");
            } else{

                    boolean supprimer = ETUDIANTS.removeIf( etu -> etu.getNom().equals(etudiant.getNom()));
                    if (supprimer){
                        System.out.println("Suppresion avec succes");

                    } else {
                        System.out.println("Suppression sans succes");
                }
            }
        }
        public void Afficher(){
            for (ETUDIANT etudiant : ETUDIANTS){
            System.out.println(etudiant);
            }
        }
    }

    public static void main(String[] args) {
        ETUDIANT ETUDIANT1 = new ETUDIANT("Ndiaye", "Mouhamed", 21);
        gerance admin = new gerance();
        admin.Ajouter(ETUDIANT1);
        admin.supprimer(ETUDIANT1);
        admin.Afficher();

    }
}
