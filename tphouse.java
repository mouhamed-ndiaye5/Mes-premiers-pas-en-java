import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class tphouse {
    public static void main(String[] args) {
      
        JFrame fenetre = new JFrame("FORMULAIRE");
        fenetre.setVisible(true);
        fenetre.setSize(400, 300);
        fenetre.setLocationRelativeTo(null);

        JPanel espace1 = new JPanel(new GridLayout(3,2,10,10));
 espace1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel login = new JLabel("Identifiant");
        JTextField champlogin = new JTextField();
        JLabel password = new JLabel("Password");
        JPasswordField champpassword = new JPasswordField();
        JButton btn = new JButton("se connecter");

        espace1.add(login);
         espace1.add(champlogin);
          espace1.add(password);
           espace1.add(champpassword);
           espace1.add(btn);

           fenetre.add(espace1); 

           //  Fenêtre principale
       
      
        
    }
}
