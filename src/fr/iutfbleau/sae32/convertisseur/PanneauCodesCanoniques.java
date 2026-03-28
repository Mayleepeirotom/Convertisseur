package fr.iutfbleau.sae32.convertisseur;

import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.GridLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import fr.iutfbleau.sae32.pif.TableCodesCanoniques;
import fr.iutfbleau.sae32.pif.CodeHuffman;
import fr.iutfbleau.sae32.pif.PaireLongueurValeur;

/**
 * La classe <code>PanneauCodesCanoniques</code> est le panneau affichant les codes canoniques de Huffman des trois composantes couleur.
 * Pour chaque composante (rouge, vert, bleu), les codes canoniques sont présentés
 * sous forme de tableau texte (valeur | code binaire canonique), disposés côte à côte.
 * Les valeurs sont affichées dans l'ordre de génération des codes canoniques
 * (tri par longueur croissante puis valeur croissante). Seules les valeurs possédant
 * un code (longueur > 0) sont affichées.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class PanneauCodesCanoniques extends JPanel {

    /**
     * Construit le panneau affichant les codes canoniques de Huffman.
     *
     * @param codesCanoniques tableau de 3 tables de codes canoniques
     */
    public PanneauCodesCanoniques(TableCodesCanoniques[] codesCanoniques) {
        super(new GridLayout(1, 3, 10, 0));

        String[] noms = {"Rouge", "Vert", "Bleu"};

        for (int i = 0; i < 3; i++) {
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 10));

            String texte = "=== " + noms[i] + " ===\n\n";
            texte += "Val | Code Canonique\n";
            texte += "----+-------------------------\n";

            // Créer une liste de paires (longueur, valeur) pour trier
            List<PaireLongueurValeur> paires = new ArrayList<PaireLongueurValeur>();
            int[] longueurs = codesCanoniques[i].getLongueurs();

            for (int val = 0; val < 256; val++) {
                if (longueurs[val] > 0) {
                    paires.add(new PaireLongueurValeur(longueurs[val], val));
                }
            }

            // Trier par longueur croissante, puis par valeur croissante
            trierPaires(paires);

            // Afficher dans l'ordre trié
            for (PaireLongueurValeur paire : paires) {
                CodeHuffman code = codesCanoniques[i].getCode(paire.getValeur());
                if (code != null) {
                    texte += String.format("%3d | %s\n", paire.getValeur(), code.toString());
                }
            }

            area.setText(texte);
            this.add(new JScrollPane(area));
        }
    }

    /**
     * Trie la liste de paires par longueur croissante, puis par valeur croissante (tri à bulles).
     *
     * @param paires la liste de paires à trier
     */
    private void trierPaires(List<PaireLongueurValeur> paires) {
        for (int i = 0; i < paires.size() - 1; i++) {
            for (int j = 0; j < paires.size() - i - 1; j++) {
                PaireLongueurValeur p1 = paires.get(j);
                PaireLongueurValeur p2 = paires.get(j + 1);

                if (p1.getLongueur() > p2.getLongueur()
                        || (p1.getLongueur() == p2.getLongueur() && p1.getValeur() > p2.getValeur())) {
                    paires.set(j, p2);
                    paires.set(j + 1, p1);
                }
            }
        }
    }
}
