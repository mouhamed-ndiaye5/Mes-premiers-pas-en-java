import java.util.Scanner;

public class pair_impair {
    public static void main(String[] args) {
        System.out.println("ENTREZ UN NOMBRE POUR SAVOIR SI C EST PAIR OU IMPAIR");
        Scanner chiffre = new Scanner(System.in);
        int nombre = chiffre.nextInt();
        if (nombre % 2 == 0){
            System.out.println("CE NOMBRE EST PAIR");
        } else{
            System.out.println("CE NOMBRE EST IMPAIR");
        }
    }
}
