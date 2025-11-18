import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TP4 {
    public static void main(String[] args) {
        
        JFrame fenetre = new JFrame("FENETRE");
        fenetre.setVisible(true);
        fenetre.setSize(150, 200);
        fenetre.setLocationRelativeTo(null);

        JPanel vide = new JPanel();

        JLabel titre = new JLabel("HELLO WORLD!");
        JButton bouton = new JButton("Bouton");

        vide.add(titre);
        vide.add(bouton);
        fenetre.add(vide);

        bouton.addActionListener(event1 ->{
             JFrame cadre = new JFrame("PAGE 2");
        cadre.setVisible(true);
        cadre.setSize(100, 100);

        
        JPanel espace = new JPanel();

        JButton btn1 = new JButton(" Bouton 1");
        JButton btn2 = new JButton("Bouton 2");
        espace.add(btn1);
        espace.add(btn2);
 
        cadre.add(espace);
// action bouton 1
        btn1.addActionListener(event ->{

      JFrame cadre1 = new JFrame("PAGE red");
        cadre1.setVisible(true);
        cadre1.setSize(100, 100);
        cadre1.getContentPane().setBackground(Color.RED);
        cadre1.setLocationRelativeTo(null);

        });
/// action bouton 2
         btn2.addActionListener(event ->{

      JFrame cadre1 = new JFrame("PAGE blue");
        cadre1.setVisible(true);
        cadre1.setSize(100, 100);
        cadre1.getContentPane().setBackground(Color.BLUE);
        cadre1.setLocationRelativeTo(null);

        });

        });
    }
}
