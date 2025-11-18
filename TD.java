import java.util.Scanner;

public class TD {

    public static void main(String[] args){
        Scanner lire = new Scanner(System.in);

        System.out.println("Entrer votre nom");
        String nom = lire.nextLine();

        System.out.println("Entrer votre prenom");
        String prenom = lire.nextLine();
        System.out.println("Votre nom est: " +nom + " Votre prenom est: " +prenom) ;



    }
}
