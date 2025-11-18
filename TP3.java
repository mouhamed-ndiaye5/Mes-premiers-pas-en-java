import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TP3 {
    public static void main(String[] args) {
        
        JFrame fenetre = new JFrame("Ma fenetre");
        fenetre.setVisible(true);
        fenetre.setSize(350, 300);
        fenetre.setLocationRelativeTo(null);

    JPanel espace = new JPanel();

    JButton btn1 = new JButton("Genie info");
    JButton btn2 = new JButton("Genie industriel");
    JButton btn3 = new JButton("management");
    JButton btn4 = new JButton("controle de qualite");
    espace.add(btn1);
 espace.add(btn2);
  espace.add(btn3);
   espace.add(btn4);

            fenetre.add(espace);

            // ajouter des ecouteurs d'evenements aux boutons
    btn1.addActionListener(e -> {
        JFrame cadre = new JFrame("Genie info");
        cadre.setVisible(true);
        cadre.setSize(300, 200);
        JPanel espace1 = new JPanel();
        JLabel btn = new JLabel("Bienvenue sur la page  genie info");
        espace1.add(btn);
        cadre.add(espace1);
    });
    ////////////////////////////////////////////////
btn2.addActionListener(e -> {
    JFrame cadre = new JFrame("Geni industril");
    cadre.setVisible(true);
    cadre.setSize(300,200);
      JPanel espace1 = new JPanel();
        JLabel btn = new JLabel("Bienvenue sur la page  genie industriel");
        espace1.add(btn);
        cadre.add(espace1);
});
/////////////////////////////////////////////////////////
btn3.addActionListener(e -> {
    JFrame cadre = new JFrame("Management");
    cadre.setVisible(true);
    cadre.setSize(300,200);
      JPanel espace1 = new JPanel();
        JLabel btn = new JLabel("Bienvenue sur la page management");
        espace1.add(btn);
        cadre.add(espace1);
});
/////////////////////////////////////////////////////
btn4.addActionListener(e -> {
    JFrame cadre = new JFrame("Control de qualite");
    cadre.setVisible(true);
    cadre.setSize(300,200);
      JPanel espace1 = new JPanel();
        JLabel btn = new JLabel("Bienvenue sur la page control de qualite");
        espace1.add(btn);
        cadre.add(espace1);
});
    

}
}
