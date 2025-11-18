import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormulaireSimple {
    public static void main(String[] args) {

        // 🔹 Fenêtre principale
        JFrame fenetre = new JFrame("Formulaire de Connexion");
        fenetre.setSize(350, 250);
       
      
        // 🔹 Panneau principal
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 🔹 Champs et labels
        JLabel labelUtilisateur = new JLabel("Nom d'utilisateur :");
        JTextField champUtilisateur = new JTextField();

        JLabel labelMotDePasse = new JLabel("Mot de passe :");
        JPasswordField champMotDePasse = new JPasswordField();

        JButton boutonConnexion = new JButton("Se connecter");
        JLabel message = new JLabel("", SwingConstants.CENTER);

        // 🔹 Ajouter les composants
        panel.add(labelUtilisateur);
        panel.add(champUtilisateur);
        panel.add(labelMotDePasse);
        panel.add(champMotDePasse);
        panel.add(boutonConnexion);

        // 🔹 Ajouter panneaux dans la fenêtre
        fenetre.add(panel, BorderLayout.CENTER);
        fenetre.add(message, BorderLayout.SOUTH);

        // 🔹 Action du bouton
        boutonConnexion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String utilisateur = champUtilisateur.getText();
                String motDePasse = new String(champMotDePasse.getPassword());

                if (utilisateur.equals("admin") && motDePasse.equals("1234")) {
                    message.setText("✅ Connexion réussie !");
                } else {
                    message.setText("❌ Identifiants incorrects.");
                }
            }
        });

        // 🔹 Afficher la fenêtre
        fenetre.setVisible(true);
    }
}
