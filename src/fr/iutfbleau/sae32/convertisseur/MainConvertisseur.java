package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import fr.iutfbleau.sae32.pif.DonneesAnalyse;
import fr.iutfbleau.sae32.pif.EcrivainPIF;
import fr.iutfbleau.sae32.pif.FrequenceTable;


/**
 * La classe <code>MainConvertisseur</code> est le point d'entrée du programme convertisseur d'images au format PIF.
 * Ce programme charge une image depuis le disque (chemin fourni en argument
 * ou sélectionné via une boîte de dialogue), calcule les données d'analyse
 * de Huffman pour les trois composantes couleur, puis ouvre une FenetreConvertisseur
 * permettant à l'utilisateur de visualiser l'analyse et de déclencher la conversion.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class MainConvertisseur {

    /**
     * Constructeur privé : cette classe n'est pas instanciable.
     */
    private MainConvertisseur() {}

    /**
     * Méthode principale du convertisseur.
     * Si des arguments sont fournis en ligne de commande, args[0] est le chemin de l'image source
     * et args[1] (optionnel) est le chemin du fichier PIF de sortie. Sans arguments, une boîte
     * de dialogue permet de sélectionner l'image. En cas d'erreur de lecture, un message d'erreur
     * est affiché et le programme se termine. Si l'image ne peut pas être convertie (composante mono-valeur),
     * la fenêtre s'ouvre quand même et le refus intervient au moment de la conversion.
     *
     * @param args les arguments de la ligne de commande ; args[0] : chemin de l'image source (optionnel) ; args[1] : chemin du fichier PIF de sortie (optionnel)
     */
    public static void main(String[] args) {
        String cheminEntree = null;
        String cheminSortie = null;

        if (args.length > 0) {
            cheminEntree = args[0];
            if (args.length > 1) {
                // Vérification que le chemin de sortie est acceptable :
                // le dossier parent doit exister (ou être null = répertoire courant)
                File fichierSortie = new File(args[1]);
                File dossierParent = fichierSortie.getParentFile();
                if (dossierParent == null || dossierParent.exists()) {
                    cheminSortie = args[1];
                }
                // Sinon cheminSortie reste null -> le JFileChooser s'ouvrira
            }

        } else {
            // Sélection interactive de l'image source
            JFileChooser selecteur = new JFileChooser();
            selecteur.setDialogTitle("Sélectionner une image à convertir");
            int resultat = selecteur.showOpenDialog(null);

            if (resultat == JFileChooser.APPROVE_OPTION) {
                cheminEntree = selecteur.getSelectedFile().getAbsolutePath();
            } else {
                System.exit(0);
            }
        }

        // Chargement de l'image
        BufferedImage image = null;
        try {
            image = ImageIO.read(new File(cheminEntree));
            if (image == null) {
                JOptionPane.showMessageDialog(null,
                    "Le fichier ne contient pas une image supportée.",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Erreur lors de la lecture du fichier :\n" + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Calcul des données d'analyse de Huffman.
        // Si une composante est mono-valeur, on garde les fréquences seules
        // et on passe le message d'erreur à la fenêtre pour l'informer
        // au moment de la conversion (pas avant).
        DonneesAnalyse donnees       = null;
        String         messageErreur = null;
        FrequenceTable[] frequences  = EcrivainPIF.genererFrequences(image);

        try {
            donnees = EcrivainPIF.genererDonneesCompletes(image);
        } catch (IllegalArgumentException e) {
            messageErreur = e.getMessage();
        }

        new FenetreConvertisseur(image, cheminSortie, donnees, frequences, messageErreur);
    }
}
