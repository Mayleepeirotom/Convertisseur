package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.awt.Font;
import fr.iutfbleau.sae32.pif.TableCodesInitiaux;
import fr.iutfbleau.sae32.pif.CodeHuffman;

/**
 * La classe <code>PanneauCodesInitiaux</code> est le panneau affichant les codes de Huffman initiaux des trois composantes couleur.
 * Pour chaque composante (rouge, vert, bleu), les codes initiaux sont présentés
 * sous forme de tableau texte (valeur | code binaire initial), disposés côte à côte.
 * Seules les valeurs possédant un code sont affichées.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class PanneauCodesInitiaux extends JPanel {

    /**
     * Construit le panneau affichant les codes de Huffman initiaux.
     *
     * @param codesInitiaux tableau de 3 tables de codes initiaux
     */
    public PanneauCodesInitiaux(TableCodesInitiaux[] codesInitiaux) {
        super(new GridLayout(1, 3, 10, 0));

        String[] noms = {"Rouge", "Vert", "Bleu"};

        for (int i = 0; i < 3; i++) {
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 10));

            String texte = "=== " + noms[i] + " ===\n\n";
            texte += "Val | Code Initial\n";
            texte += "----+-------------------------\n";

            CodeHuffman[] codes = codesInitiaux[i].getCodes();
            for (int val = 0; val < 256; val++) {
                if (codes[val] != null) {
                    texte += String.format("%3d | %s\n", val, codes[val].toString());
                }
            }

            area.setText(texte);
            this.add(new JScrollPane(area));
        }
    }
}
