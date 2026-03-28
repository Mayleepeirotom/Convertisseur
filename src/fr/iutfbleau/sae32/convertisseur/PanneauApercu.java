package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.image.BufferedImage;

/**
 * La classe <code>PanneauApercu</code> est le panneau affichant un aperçu miniature de l'image à convertir.
 * Les dimensions réelles de l'image sont affichées en en-tête. L'image est dessinée
 * dans un SousPanneauDessin : si elle dépasse 400 × 400 pixels, elle est affichée réduite en conservant les proportions.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class PanneauApercu extends JPanel {

    /**
     * Construit le panneau d'aperçu à partir de l'image source.
     *
     * @param image l'image source à prévisualiser
     */
    public PanneauApercu(BufferedImage image) {
        super(new BorderLayout());

        int largeurImage = image.getWidth();
        int hauteurImage = image.getHeight();

        JLabel labelInfo = new JLabel(
            "Image : " + largeurImage + " x " + hauteurImage + " pixels",
            JLabel.CENTER
        );

        // Calcul des dimensions d'affichage en respectant les proportions
        int maxDimension = 400;
        int largeurAffichage;
        int hauteurAffichage;

        if (largeurImage > maxDimension || hauteurImage > maxDimension) {
            double ratio = Math.min(
                (double) maxDimension / largeurImage,
                (double) maxDimension / hauteurImage
            );
            largeurAffichage = (int) (largeurImage * ratio);
            hauteurAffichage = (int) (hauteurImage * ratio);
        } else {
            largeurAffichage = largeurImage;
            hauteurAffichage = hauteurImage;
        }

        SousPanneauDessin panneauDessin = new SousPanneauDessin(image, largeurAffichage, hauteurAffichage);

        this.add(labelInfo,     BorderLayout.NORTH);
        this.add(panneauDessin, BorderLayout.CENTER);
    }
}
