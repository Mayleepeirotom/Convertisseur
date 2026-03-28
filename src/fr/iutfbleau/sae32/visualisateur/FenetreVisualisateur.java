package fr.iutfbleau.sae32.visualisateur;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.IOException;
import fr.iutfbleau.sae32.pif.LecteurPIF;

/**
 * La classe <code>FenetreVisualisateur</code> est la fenêtre principale du visualisateur d'images PIF.
 * Cette fenêtre charge et décode un fichier PIF via LecteurPIF, puis affiche l'image obtenue
 * dans un PanneauImage. La taille de la fenêtre est adaptée automatiquement aux dimensions
 * de l'image, dans la limite de 80 % de la résolution de l'écran. La fenêtre est redimensionnable.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class FenetreVisualisateur extends JFrame {

    /**
     * Construit la fenêtre, charge l'image depuis le fichier PIF indiqué et l'affiche dans un PanneauImage.
     *
     * @param cheminFichier le chemin vers le fichier PIF à visualiser
     * @throws IOException si le fichier est introuvable ou invalide
     */
    public FenetreVisualisateur(String cheminFichier) throws IOException {
        super("Visualisateur PIF - " + cheminFichier);

        // Charger l'image depuis le fichier PIF
        BufferedImage image = LecteurPIF.lire(cheminFichier);

        // Créer le panneau d'affichage
        PanneauImage panneau = new PanneauImage(image);

        this.setLayout(new BorderLayout());
        this.add(panneau, BorderLayout.CENTER);

        // Taille initiale adaptée à l'image, limitée à 80 % de l'écran
        // Utiliser pack() pour tenir compte des bordures de la fenêtre
        this.pack();
        
        // Limiter la taille maximale à 80% de l'écran si nécessaire
        Dimension tailleEcran = Toolkit.getDefaultToolkit().getScreenSize();
        int largeurMax = (int) (tailleEcran.width  * 0.8);
        int hauteurMax = (int) (tailleEcran.height * 0.8);
        
        Dimension tailleActuelle = this.getSize();
        if (tailleActuelle.width > largeurMax || tailleActuelle.height > hauteurMax) {
            int largeur = Math.min(tailleActuelle.width, largeurMax);
            int hauteur = Math.min(tailleActuelle.height, hauteurMax);
            this.setSize(largeur, hauteur);
        }
        this.setLocationRelativeTo(null);
        this.setResizable(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}
