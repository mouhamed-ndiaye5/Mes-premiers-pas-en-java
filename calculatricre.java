package first_step;
import java.util.Scanner;

public class calculatricre {
    public static void main(String[] args) {
        Scanner calculer = new Scanner(System.in);
        
        int nombre1 = calculer.nextInt();
        String operateur = calculer.next();
        int nombre2 = calculer.nextInt();
        switch (operateur) {
            case "+":
                System.out.println("Resultat: " + (nombre1 + nombre2));
                break;
                 case "-":
                 if (nombre2  > nombre1){
                    System.out.println("IMPOSSIBLE");
                 } else {
                System.out.println("Resultat: " + (nombre1 - nombre2)); }
                break;
                 case "x":
                System.out.println("Resultat: " + (nombre1 * nombre2));
                break;
                 case "/":
                 if (nombre2  > nombre1){
                    System.out.println("IMPOSSIBLE");
                 } else{
                System.out.println("Resultat: " + (nombre1 / nombre2));
                 }
                break;
        
           
        }
    }
}
