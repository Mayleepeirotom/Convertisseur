package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.image.BufferedImage;

/**
 * La classe <code>SousPanneauDessin</code> est le panneau qui dessine une image redimensionnée centrée, via paintComponent.
 * Utilisé par PanneauApercu pour afficher la miniature de l'image à convertir.
 * L'image est dessinée aux dimensions calculées à la construction.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class SousPanneauDessin extends JPanel {

    /**
     * Image à dessiner dans ce panneau.
     */
    private BufferedImage image;

    /**
     * Largeur d'affichage calculée (après réduction éventuelle).
     */
    private int largeurAffichage;

    /**
     * Hauteur d'affichage calculée (après réduction éventuelle).
     */
    private int hauteurAffichage;

    /**
     * Construit un panneau de dessin pour l'image donnée aux dimensions spécifiées.
     *
     * @param image            l'image à dessiner
     * @param largeurAffichage largeur cible d'affichage (en pixels)
     * @param hauteurAffichage hauteur cible d'affichage (en pixels)
     */
    public SousPanneauDessin(BufferedImage image, int largeurAffichage, int hauteurAffichage) {
        super();
        this.image = image;
        this.largeurAffichage = largeurAffichage;
        this.hauteurAffichage = hauteurAffichage;
        this.setPreferredSize(new Dimension(largeurAffichage, hauteurAffichage));
    }

    /**
     * Dessine l'image centrée dans le panneau, à la taille calculée.
     *
     * @param pinceau le contexte graphique fourni par Swing
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        Graphics secondPinceau = pinceau.create();

        if (this.isOpaque()) {
            secondPinceau.setColor(this.getBackground());
            secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        }

        // Centrage de l'image dans le panneau
        int x = (this.getWidth()  - this.largeurAffichage) / 2;
        int y = (this.getHeight() - this.hauteurAffichage) / 2;

        secondPinceau.drawImage(this.image, x, y, this.largeurAffichage, this.hauteurAffichage, this);
    }
}
