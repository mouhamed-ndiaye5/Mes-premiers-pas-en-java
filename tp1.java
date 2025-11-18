import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class tp1 {
    public static void main(String[] args) {
        JFrame cadre = new JFrame("Cadre de travail");
        cadre.setVisible(true);
        cadre.setSize(300, 400); //la taille du cadre (width, height)
        cadre.setLocationRelativeTo(null); // afficher le cadre au milieu

        JPanel espace = new JPanel();
        JButton btn = new JButton("Validation");
        espace.add(btn);
        cadre.add(espace);

        btn.addActionListener (new ActionListener() {

            public void actionPerformed(ActionEvent e){
 JFrame cadre = new JFrame("cadre2");
            cadre.setVisible(true);
            cadre.setSize(200, 200);
            JPanel espace = new JPanel();
            JButton btn = new JButton("Nouveau Bouton");
           
            espace.add(btn);
            cadre.add(espace);
            }
           

        });

    }
}
