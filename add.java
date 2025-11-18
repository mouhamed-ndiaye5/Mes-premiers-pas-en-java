package first_step;
import java.util.Scanner;

public class add {
    public static void main(String[] args) {
        System.out.println("ENTREZ UN PREMIER NOMBRE");
        Scanner prend = new Scanner(System.in);
        int nbr1 = prend.nextInt();
        System.out.println("ENTREZ UN DEUXIEME NOMBRE");
        Scanner prends = new Scanner(System.in);
        int nbr2 = prends.nextInt();
        int somme = nbr1 + nbr2 ;
        System.out.println("La somme des deux nombres que vous venez de saisir est : " + somme);

    }
}
