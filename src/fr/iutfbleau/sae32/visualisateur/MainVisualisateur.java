package fr.iutfbleau.sae32.visualisateur;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.IOException;

/**
 * La classe <code>MainVisualisateur</code> est le point d'entrée du programme visualisateur d'images PIF.
 * Ce programme ouvre un fichier PIF (spécifié en argument ou sélectionné via une boîte de dialogue)
 * et l'affiche dans une FenetreVisualisateur. En cas d'erreur de lecture, un message d'erreur
 * est affiché et le programme se termine.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class MainVisualisateur {

    /**
     * Constructeur privé : cette classe n'est pas instanciable.
     */
    private MainVisualisateur() {}

    /**
     * Méthode principale du visualisateur.
     * Si un argument est fourni en ligne de commande, il est utilisé comme chemin du fichier PIF.
     * Sinon, une boîte de dialogue permet à l'utilisateur de sélectionner le fichier.
     *
     * @param args les arguments de la ligne de commande ; args[0] est le chemin optionnel du fichier PIF
     */
    public static void main(String[] args) {
        String cheminFichier = null;

        if (args.length > 0) {
            cheminFichier = args[0];
        } else {
            // Sélection interactive du fichier via une boîte de dialogue
            JFileChooser selecteur = new JFileChooser();
            selecteur.setDialogTitle("Sélectionner un fichier PIF");
            int resultat = selecteur.showOpenDialog(null);

            if (resultat == JFileChooser.APPROVE_OPTION) {
                cheminFichier = selecteur.getSelectedFile().getAbsolutePath();
            } else {
                System.exit(0);
            }
        }

        try {
            new FenetreVisualisateur(cheminFichier);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Erreur lors de la lecture du fichier :\n" + e.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}
