// MOUHAMADOU NDIAYE : TRAITEMENT SUJET 1

import javax.swing.*;
import java.awt.*;

public class SUJET1 {

    public static void main(String[] args) {

     JFrame fenetre = new JFrame("INTERFACE");
     fenetre.setSize(550,300);
     fenetre.setLocationRelativeTo(null);
 // pour le titre
     JPanel panel_titre = new JPanel();
     panel_titre.setBorder(BorderFactory.createEmptyBorder(15, 25,5,25));
     JLabel titre = new JLabel("INTERFACE DE GESTION DE CLIC");
     panel_titre.add(titre);
     fenetre.add(panel_titre, BorderLayout.NORTH);
 // pour le champs de nom
        JPanel panel_champs = new JPanel(new GridLayout(1,2, 15, 15));
        panel_champs.setBorder(BorderFactory.createEmptyBorder(15, 5,95,25));
        JLabel nom = new JLabel("NOM: ");
        JTextField champ_nom = new JTextField();

        panel_champs.add(nom);
        panel_champs.add(champ_nom);
        fenetre.add(panel_champs, BorderLayout.CENTER);

// pour les boutons
        JPanel panel_bouton = new JPanel(new GridLayout(1,2, 15, 15));
panel_bouton.setBorder(BorderFactory.createEmptyBorder(20,105,15,105));


JButton afficher = new JButton("Afficher");
JButton effacer = new JButton("Effacer");

panel_bouton.add(afficher);
panel_bouton.add(effacer);
fenetre.add(panel_bouton,BorderLayout.SOUTH);

// pour la zone de texte

        JPanel panel_affichage = new JPanel();
        panel_affichage.setBorder(BorderFactory.createEmptyBorder(15,5,15,5));
        JTextArea zone_texte = new JTextArea(10, 15);
        zone_texte.setEditable(false);

        panel_affichage.add(zone_texte);
        fenetre.add(panel_affichage,BorderLayout.EAST);
        // afficher dans la zone de texte
afficher.addActionListener(event ->{

    if (champ_nom.getText().isEmpty()){
        zone_texte.setText("Remplissez le champ nom");
    }
    else {
zone_texte.setText("Bonjour "+champ_nom.getText());
    }
});
// reinitialiser les donnees des champs
        effacer.addActionListener(event ->{
            champ_nom.setText("");
            zone_texte.setText("");
        });



     fenetre.setVisible(true);
    }
}