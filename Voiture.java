public class Voiture {
    private String marque;
    private String modele ;
    private int annee;
    void getMarque(){
     System.out.println(this.marque); 
    }
    void getModele(){
System.out.println(this.modele); 
    }
    void getAnnee(){
        System.out.println(this.annee); 
    }
    void setMarque(String marque){
         this.marque = marque ;
    }
    void setModele(String modele){
      this.modele = modele ;
    }
    void setAnnee(int annee){
this.annee = annee ;
    }
    public class Main{
public static void main(String[] args) {
    Voiture Toyota = new Voiture();
    Toyota.setMarque("TOYOTA");
    Toyota.getMarque();
}
    }
}
