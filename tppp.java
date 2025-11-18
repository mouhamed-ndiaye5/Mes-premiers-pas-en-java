import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;


public class tppp {
    public static class premier{
private String user;
private String password;
public void premier(String user,String password){
    this.user = user;
    this.password = password;
}
public String getUser(){
    return this.user;
}
public String getPassword(){
    return this.password;
}
public void setUser(String user){
    this.user = user;
}
public void setPassword(String password){
    this.password = password;
}
public String toString(){
    return "USER"+this.user+" PASSWORD"+this.password;
        }
    }
    public static  class deuxieme{
       private ArrayList<String> UTILISATEURS = new ArrayList<>();

       public void Ajouter(String Utilisateur, JLabel text){
           UTILISATEURS.add(Utilisateur);
           text.setText("CONNEXION AVEC SUCCÉS");
       }
       public void rechercher(String Utilisateur, JLabel text){
           if (UTILISATEURS.isEmpty()){
               text.setText("Desoler la liste est vide");
           }else{
               boolean touver = false;
                       for (String etudiant : UTILISATEURS){
                           if (etudiant.equals(Utilisateur)){
                               touver = true;
                               break;
                               
                           }
                       }
           }
       }
    }
    public static void main(String[] args) {

        JFrame cadre = new JFrame("FENETRE ");
        cadre.setSize(400,300);
        cadre.setLocationRelativeTo(null);

        JPanel espace = new JPanel(new GridLayout(3, 2, 2, 2));
        espace.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JLabel user = new JLabel("User : ");
        JLabel pass = new JLabel("Password : ");
        JTextField champ_user = new JTextField();
        JTextField champ_pass = new JTextField();
        espace.add(user);  espace.add(champ_user);
        espace.add(pass);  espace.add(champ_pass);
        JButton btn = new JButton("Ajouter");
        espace.add(btn);
        JPanel bouton = new JPanel();
        JLabel message = new JLabel("", SwingConstants.CENTER);
        bouton.add(message);
        cadre.add(espace, BorderLayout.CENTER);
        cadre.add(bouton, BorderLayout.SOUTH);
        btn.addActionListener(event -> {
            String id = champ_user.getText();
            String password = champ_pass.getText();
            if (id.equals("Mouhamed") &&  password.equals("256666")) {
                message.setText("Bonne vérification");
            } else{
                message.setText("Erreur");
            }
        });


        cadre.setVisible(true);

    }
}
