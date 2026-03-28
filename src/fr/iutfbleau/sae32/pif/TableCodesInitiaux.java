package fr.iutfbleau.sae32.pif;

import java.util.Map;

/**
 * La classe <code>TableCodesInitiaux</code> stocke les codes de Huffman
 * initiaux (non canoniques) pour une composante couleur.
 * Cette table stocke un <code>CodeHuffman</code> pour chacune des 256 valeurs possibles (0 à 255).
 * Elle est construite à partir de la carte {@code Map<Integer, CodeHuffman>} produite par <code>ArbreHuffman</code>.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class TableCodesInitiaux {

    /**
     * Tableau de 256 codes : codes[i] est le code de Huffman de la valeur i, ou null si cette valeur n'apparaît pas.
     */
    private CodeHuffman[] codes;

    /**
     * Construit la table des codes initiaux à partir d'une association valeur -> code.
     *
     * @param codesMap la table associant chaque valeur (0 à 255) à son code
     */
    public TableCodesInitiaux(Map<Integer, CodeHuffman> codesMap) {
        this.codes = new CodeHuffman[256];
        for (int i = 0; i < 256; i++) {
            this.codes[i] = codesMap.get(i);
        }
    }

    /**
     * Renvoie le code de Huffman initial associé à la valeur donnée.
     *
     * @param valeur la valeur du symbole (0 à 255)
     * @return le code correspondant, ou null si la valeur n'est pas présente dans la table
     */
    public CodeHuffman getCode(int valeur) {
        if (valeur >= 0 && valeur < 256) {
            return this.codes[valeur];
        }
        return null;
    }

    /**
     * Renvoie l'intégralité du tableau des codes.
     * La case i contient le code de la valeur i, ou null si elle n'est pas présente.
     *
     * @return le tableau de 256 codes (certaines cases peuvent être null)
     */
    public CodeHuffman[] getCodes() {
        return this.codes;
    }
}
