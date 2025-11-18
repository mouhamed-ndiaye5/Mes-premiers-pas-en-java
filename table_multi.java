import java.util.Scanner;

public class table_multi {
    public static void main(String[] args) {
        int i;
        System.out.println("Entrez un nombre pour generer sa table de multiplication");
        Scanner scanf = new Scanner((System.in));
        int nombre = scanf.nextInt(); 
        for (i = 1; i<=10; i++ ){
            int table_multi = nombre * i;
            System.out.println(i +" x "+ nombre+" = "+table_multi);
        }
    }
}
