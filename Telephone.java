
public class Telephone{
public String marque;
public String modele;
public int baterie;
public void appeler(){
    System.out.println("Appel en cours");
    this.baterie -= 2;
}
void envoyer_message(){
    System.out.println("Vous avez envoyer un message");
      this.baterie -= 5;
}
void recharger(){
    System.out.println( "La baterie est maintenant à " + (this.baterie += 100));
}

 public class Main {

     public static void main(String[] args) {
    Telephone apple = new Telephone();
    apple.marque = "SAMSUNG";
    apple.baterie= 7;
    apple.envoyer_message();
    System.out.println(apple.baterie);
    }
}
}

  




