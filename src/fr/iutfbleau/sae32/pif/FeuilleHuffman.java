package fr.iutfbleau.sae32.pif;

/**
 * La classe <code>FeuilleHuffman</code> représente une feuille dans l'arbre de Huffman.
 * Une feuille correspond à un symbole (valeur de couleur entre 0 et 255)
 * et à sa fréquence d'apparition dans l'image traitée.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class FeuilleHuffman extends NoeudHuffman {

    /**
     * Valeur de couleur (entre 0 et 255) représentée par cette feuille.
     */
    private int valeur;

    /**
     * Construit une feuille de Huffman pour une valeur de couleur donnée.
     *
     * @param valeur    la valeur du symbole (0 à 255)
     * @param frequence le nombre d'occurrences de cette valeur dans l'image
     */
    public FeuilleHuffman(int valeur, int frequence) {
        super(frequence);
        this.valeur = valeur;
    }

    /**
     * Renvoie la valeur de couleur associée à cette feuille.
     *
     * @return la valeur du symbole (0 à 255)
     */
    public int getValeur() {
        return this.valeur;
    }

    /**
     * Indique que ce nœud est une feuille.
     *
     * @return true toujours
     */
    @Override
    public boolean estFeuille() {
        return true;
    }
}
