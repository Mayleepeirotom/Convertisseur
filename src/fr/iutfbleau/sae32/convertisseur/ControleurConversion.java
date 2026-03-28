package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import fr.iutfbleau.sae32.pif.EcrivainPIF;

/**
 * La classe <code>ControleurConversion</code> est le contrôleur déclenchant la conversion d'une image vers le format PIF.
 * Implémente ActionListener pour être associé au bouton « Convertir en PIF » de la FenetreConvertisseur.
 * Lorsque l'action est déclenchée, si un message d'erreur est connu (image non convertible),
 * le refus est expliqué à l'utilisateur. Sinon, ce contrôleur détermine le chemin de sortie
 * (fourni à la construction ou demandé via une boîte de dialogue), puis délègue l'écriture à EcrivainPIF.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class ControleurConversion implements ActionListener {

    /**
     * Image source à convertir au format PIF.
     */
    private BufferedImage image;

    /**
     * Chemin de sortie suggéré pour le fichier PIF, ou null pour laisser l'utilisateur le choisir.
     */
    private String cheminSortieSuggere;

    /**
     * Message expliquant pourquoi la conversion est impossible, ou null si l'image est convertible.
     */
    private String messageErreur;

    /**
     * Construit un contrôleur de conversion.
     *
     * @param image               l'image à convertir
     * @param cheminSortieSuggere le chemin de sortie prédéfini, ou null si l'utilisateur doit le choisir
     * @param messageErreur       raison du refus de conversion, ou null si la conversion est possible
     */
    public ControleurConversion(BufferedImage image, String cheminSortieSuggere,
                                String messageErreur) {
        this.image = image;
        this.cheminSortieSuggere = cheminSortieSuggere;
        this.messageErreur = messageErreur;
    }

    /**
     * Lance la conversion lorsque l'action est déclenchée.
     * Si l'image n'est pas convertible, affiche le motif de refus et ne fait rien.
     * Sinon, détermine le chemin de sortie, écrit le fichier PIF et affiche un message de confirmation ou d'erreur.
     *
     * @param e l'événement d'action déclenché par le bouton
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        // Refus de conversion si une composante est mono-valeur
        if (this.messageErreur != null) {
            JOptionPane.showMessageDialog(null,
                "Conversion refusée :\n\n" + this.messageErreur
                + "\n\nLe format PIF ne peut pas représenter une image"
                + "\ndont une composante couleur n'a qu'une seule valeur distincte.",
                "Conversion impossible",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        String cheminSortie = this.cheminSortieSuggere;

        // Si pas de chemin prédéfini, ouvrir un sélecteur de fichier
        if (cheminSortie == null) {
            JFileChooser selecteur = new JFileChooser();
            selecteur.setDialogTitle("Enregistrer en PIF");
            int resultat = selecteur.showSaveDialog(null);

            if (resultat == JFileChooser.APPROVE_OPTION) {
                cheminSortie = selecteur.getSelectedFile().getAbsolutePath();

                if (!cheminSortie.toLowerCase().endsWith(".pif")) {
                    cheminSortie += ".pif";
                }
            } else {
                return;
            }
        }

        try {
            EcrivainPIF.ecrire(this.image, cheminSortie);
            JOptionPane.showMessageDialog(null,
                "Fichier PIF créé avec succès :\n" + cheminSortie,
                "Conversion réussie",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null,
                "Conversion impossible :\n" + ex.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                "Erreur lors de l'écriture du fichier :\n" + ex.getMessage(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
