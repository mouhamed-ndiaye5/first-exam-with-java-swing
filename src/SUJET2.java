// MOUHAMADOU NDIAYE : TRAITEMENT SUJET2

import javax.swing.*;
import java.awt.*;

public class SUJET2 {

    public static void main(String[] args) {
        // Accueil
  JFrame fenetre = new JFrame(" Accueil ");
  fenetre.setSize(450,200);

        fenetre.setLocationRelativeTo(null);
        // pour le titre
JPanel panel_titre = new JPanel();
panel_titre.setBorder(BorderFactory.createEmptyBorder(25, 15 , 5, 15));
JLabel titre = new JLabel("Bienvenue dans la Galerie Photo");
panel_titre.add(titre);
fenetre.add(panel_titre, BorderLayout.NORTH);
// pour les boutons
        JPanel panel_bouton = new JPanel(new GridLayout(1,3, 5, 5));
        panel_bouton.setBorder(BorderFactory.createEmptyBorder(5, 5, 55, 5));
JButton voir = new JButton("Voir les photos");
        JButton a_propos = new JButton("A propos");
        JButton quitter = new JButton("Quitter");
        panel_bouton.add(voir);
        panel_bouton.add(a_propos);
        panel_bouton.add(quitter);

        fenetre.add(panel_bouton,BorderLayout.CENTER);
// pour voir les photos
        voir.addActionListener(event -> {
            JFrame fenetre2 = new JFrame("Galerie d'images");
            fenetre2.setSize(450,200);
            fenetre2.setLocationRelativeTo(null);
JPanel panel_image = new JPanel(new GridLayout(2, 1, 5, 5));
            panel_image.setBorder(BorderFactory.createEmptyBorder(35, 135, 15, 35));
            JLabel image = new JLabel("AFFICHAGE IMAGES ACTUELLES");
            JLabel image2 = new JLabel("");
            panel_image.add(image);
            panel_image.add(image2);
            fenetre2.add(panel_image,BorderLayout.NORTH);

            JPanel panel_bouton2 = new JPanel(new GridLayout(1,3, 5, 5));
            panel_bouton2.setBorder(BorderFactory.createEmptyBorder(5, 5, 35, 5));
            JButton suivant = new JButton("SUIVANT");
            JButton precedent = new JButton("PRECEDENT");
            JButton retour = new JButton("RETOUR");

            panel_bouton2.add(suivant);
            panel_bouton2.add(precedent);
            panel_bouton2.add(retour);
            fenetre2.add(panel_bouton2,BorderLayout.SOUTH);

            fenetre2.add(panel_bouton2,BorderLayout.CENTER);
            // tableau d'image
            String[] images = {"photo1.jpg", "photo2.jpg", "photo3.jpg"};
            image2.setText(images[0]);

           int [] index2 = {0};
            suivant.addActionListener(e -> {
  index2[0]++;
  image2.setText(images[index2[0]]);
            });
            precedent.addActionListener(e -> {
                index2[0]--;
                image2.setText(images[index2[0]]);
            });

            retour.addActionListener(e -> {
fenetre.setVisible(true);
fenetre2.setVisible(false);
            });

            fenetre2.setVisible(true);
        });

// pour a propos
        a_propos.addActionListener(event -> {

fenetre.setVisible(false);
JDialog dialog = new JDialog(fenetre,"Boite dialogue", true);
dialog.setSize(470,150);
dialog.setLocationRelativeTo(null);
            JPanel panel_text = new JPanel(new GridLayout(2,1,9,5));
            panel_text.setBorder(BorderFactory.createEmptyBorder(15, 45, 15, 45));
            JLabel text_dialog = new JLabel("Application créée par Mouhamadou Ndiaye | ENSUP AFRIQUE");

            JPanel panel_logo = new JPanel(new GridLayout(1,2,5,5));
            panel_text.setBorder(BorderFactory.createEmptyBorder(15, 45, 15, 45));
            JLabel logo = new JLabel("LOGO : ENSUP AFRIQUE");

            panel_text.add(text_dialog);
            panel_text.add(logo);
dialog.add(panel_text, BorderLayout.NORTH);
JPanel bouton = new JPanel();
bouton.setBorder(BorderFactory.createEmptyBorder(5, 45, 5, 45));

JButton fermer = new JButton("Fermer");
bouton.add(fermer);
dialog.add(bouton,BorderLayout.CENTER);
fermer.addActionListener(e -> {
    dialog.setVisible(false);
    fenetre.setVisible(true);
});

            dialog.setVisible(true);
        });
// pour quitter
        quitter.addActionListener(event -> {
            System.exit(0);
        });


        fenetre.setVisible(true);
    }
}
