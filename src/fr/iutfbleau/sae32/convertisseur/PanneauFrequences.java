package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.awt.Font;
import fr.iutfbleau.sae32.pif.FrequenceTable;

/**
 * La classe <code>PanneauFrequences</code> est le panneau affichant les tables de fréquences des trois composantes couleur.
 * Les fréquences sont présentées sous forme de tableau texte à colonnes (valeur | fréquence)
 * pour chacune des composantes rouge, vert et bleu, disposées côte à côte.
 * Seules les valeurs dont la fréquence est non nulle apparaissent.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class PanneauFrequences extends JPanel {

    /**
     * Construit le panneau affichant les trois tables de fréquences.
     *
     * @param frequences tableau de 3 tables de fréquences
     */
    public PanneauFrequences(FrequenceTable[] frequences) {
        super(new GridLayout(1, 3, 10, 0));

        String[] noms = {"Rouge", "Vert", "Bleu"};

        for (int i = 0; i < 3; i++) {
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 11));

            String texte = "=== " + noms[i] + " ===\n\n";
            texte += "Valeur | Fréquence\n";
            texte += "-------+----------\n";

            for (int val = 0; val < 256; val++) {
                int freq = frequences[i].getFrequence(val);
                if (freq > 0) {
                    texte += String.format("  %3d  | %8d\n", val, freq);
                }
            }

            texte += "\nValeurs distinctes : ";
            texte += frequences[i].getNombreValeursDistinctes();

            area.setText(texte);
            this.add(new JScrollPane(area));
        }
    }
}
