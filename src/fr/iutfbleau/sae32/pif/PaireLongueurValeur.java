package fr.iutfbleau.sae32.pif;

/**
 * La classe <code>PaireLongueurValeur</code> représente une paire (longueur, valeur) utilisée lors du tri pour la génération des codes canoniques de Huffman.
 * Cette classe à portée de package associe un symbole (valeur) à la longueur de son code initial,
 * afin de permettre au tri de TableCodesCanoniques d'ordonner les symboles par longueur croissante
 * puis par valeur croissante.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class PaireLongueurValeur {

    /**
     * Longueur du code de Huffman (nombre de bits).
     */
    private int longueur;

    /**
     * Valeur du symbole associé (0 à 255).
     */
    private int valeur;

    /**
     * Construit une paire (longueur, valeur).
     *
     * @param longueur la longueur du code en bits
     * @param valeur   la valeur du symbole (0 à 255)
     */
    public PaireLongueurValeur(int longueur, int valeur) {
        this.longueur = longueur;
        this.valeur = valeur;
    }

    /**
     * Renvoie la longueur du code (nombre de bits).
     *
     * @return la longueur du code en bits
     */
    public int getLongueur() {
        return this.longueur;
    }

    /**
     * Renvoie la valeur du symbole associé.
     *
     * @return la valeur du symbole (0 à 255)
     */
    public int getValeur() {
        return this.valeur;
    }
}
