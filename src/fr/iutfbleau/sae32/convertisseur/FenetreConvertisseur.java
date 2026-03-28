package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.image.BufferedImage;
import fr.iutfbleau.sae32.pif.DonneesAnalyse;
import fr.iutfbleau.sae32.pif.FrequenceTable;

/**
 * La classe <code>FenetreConvertisseur</code> est la fenêtre principale du convertisseur d'images au format PIF.
 * Cette fenêtre présente les données d'analyse de Huffman d'une image sous quatre vues navigables
 * (via des boutons en haut de fenêtre) : Aperçu (miniature de l'image source), Fréquences
 * (tables de fréquences par composante), Codes Initiaux (codes de Huffman non canoniques),
 * et Codes Canoniques (codes canoniques). Si l'image n'est pas convertible (une composante mono-valeur),
 * les panneaux de codes affichent un message explicatif et la conversion est refusée au clic.
 * Un bouton « Convertir en PIF » déclenche la conversion via ControleurConversion.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class FenetreConvertisseur extends JFrame {

    /**
     * Construit et affiche la fenêtre du convertisseur.
     *
     * @param image          l'image source à convertir
     * @param cheminSortie   le chemin de sortie suggéré pour le fichier PIF, ou null pour demander à l'utilisateur
     * @param donnees        les données d'analyse complètes, ou null si l'image n'est pas convertible
     * @param frequences     les tables de fréquences (toujours disponibles)
     * @param messageErreur  message expliquant pourquoi la conversion est impossible, ou null si la conversion est possible
     */
    public FenetreConvertisseur(BufferedImage image, String cheminSortie,
                                DonneesAnalyse donnees, FrequenceTable[] frequences,
                                String messageErreur) {
        super("Convertisseur PIF - Analyse de l'image");

        this.setLayout(new BorderLayout(10, 10));

        // Panneau de navigation en cartes
        CardLayout cardLayout = new CardLayout();
        JPanel panneauCartes = new JPanel(cardLayout);

        // Panneau aperçu — toujours disponible
        PanneauApercu panneauApercu = new PanneauApercu(image);

        // Panneau fréquences — toujours disponible
        PanneauFrequences panneauFrequences = new PanneauFrequences(frequences);

        // Panneaux codes — disponibles uniquement si la conversion est possible
        JPanel panneauCodesInitiaux;
        JPanel panneauCodesCanoniques;

        if (donnees != null) {
            panneauCodesInitiaux   = new PanneauCodesInitiaux(donnees.getCodesInitiaux());
            panneauCodesCanoniques = new PanneauCodesCanoniques(donnees.getCodesCanoniques());
        } else {
            panneauCodesInitiaux   = creerPanneauErreur(messageErreur);
            panneauCodesCanoniques = creerPanneauErreur(messageErreur);
        }

        panneauCartes.add(panneauApercu,"APERCU");
        panneauCartes.add(panneauFrequences,"FREQUENCES");
        panneauCartes.add(panneauCodesInitiaux,"CODES_INITIAUX");
        panneauCartes.add(panneauCodesCanoniques,"CODES_CANONIQUES");

        // Panneau de boutons de navigation en haut
        JPanel panneauNavigation = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        ControleurNavigation controleurNav = new ControleurNavigation(panneauCartes, cardLayout);

        JButton boutonApercu = new JButton("Aperçu");
        boutonApercu.setActionCommand("APERCU");
        boutonApercu.addActionListener(controleurNav);

        JButton boutonFrequences = new JButton("Fréquences");
        boutonFrequences.setActionCommand("FREQUENCES");
        boutonFrequences.addActionListener(controleurNav);

        JButton boutonCodesInitiaux = new JButton("Codes Initiaux");
        boutonCodesInitiaux.setActionCommand("CODES_INITIAUX");
        boutonCodesInitiaux.addActionListener(controleurNav);

        JButton boutonCodesCanoniques = new JButton("Codes Canoniques");
        boutonCodesCanoniques.setActionCommand("CODES_CANONIQUES");
        boutonCodesCanoniques.addActionListener(controleurNav);

        panneauNavigation.add(boutonApercu);
        panneauNavigation.add(boutonFrequences);
        panneauNavigation.add(boutonCodesInitiaux);
        panneauNavigation.add(boutonCodesCanoniques);

        // Panneau du bas avec le bouton de conversion
        JPanel panneauSud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton boutonConvertir = new JButton("Convertir en PIF");
        ControleurConversion controleur = new ControleurConversion(image, cheminSortie, messageErreur);
        boutonConvertir.addActionListener(controleur);
        panneauSud.add(boutonConvertir);

        this.add(panneauNavigation,BorderLayout.NORTH);
        this.add(panneauCartes,BorderLayout.CENTER);
        this.add(panneauSud,BorderLayout.SOUTH);

        this.setSize(1000, 700);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    /**
     * Crée un panneau affichant un message d'erreur explicatif, utilisé à la place des tables de codes
     * quand la conversion est impossible.
     *
     * @param message le message à afficher
     * @return un panneau contenant le message centré
     */
    private JPanel creerPanneauErreur(String message) {
        JPanel panneau = new JPanel(new BorderLayout());
        JTextArea zone = new JTextArea(
            "Conversion impossible :\n\n" + message
            + "\n\nLes codes de Huffman ne peuvent pas être calculés"
            + "\npour une composante ne contenant qu'une seule valeur."
        );
        zone.setEditable(false);
        panneau.add(zone, BorderLayout.CENTER);
        return panneau;
    }
}
