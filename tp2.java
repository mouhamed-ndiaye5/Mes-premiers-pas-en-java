import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class tp2 {
    public static void main(String[] args) {
        JFrame fenetre = new JFrame("Fenetre");
        fenetre.setVisible(true);
        fenetre.setSize(500, 250);
        fenetre.setLocationRelativeTo(null);
        // espace pour bouton
        JPanel espace = new JPanel();
        
        JButton btn = new JButton("Validation");
        JButton btn1 = new JButton("Solution");
// ajouter  bouton dans espace et espace dans fenetre
        espace.add(btn);
        espace.add(btn1);
        fenetre.add(espace);
        btn.addActionListener( new ActionListener() {
            public void actionPerformed(ActionEvent e){
JFrame cadre = new JFrame("CADRE");
cadre.setVisible(true);
cadre.setSize(300, 200);
 JPanel espace = new JPanel();
  JButton btn = new JButton("BONJOUR ET BIENVENU CHEZ NOUS");
   espace.add(btn);
    cadre.add(espace);
            }
        });
    }
}
