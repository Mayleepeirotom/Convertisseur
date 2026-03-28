package fr.iutfbleau.sae32.pif;

/**
 * La classe <code>FrequenceTable</code> stocke les fréquences d'apparition
 * de valeurs de couleur (0 à 255).
 * Elle est utilisée pour comptabiliser le nombre d'occurrences de chaque valeur
 * dans une composante couleur (rouge, vert ou bleu) d'une image.
 * Cette table sert de point de départ à la construction de l'arbre de Huffman.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class FrequenceTable {

    /**
     * Tableau de 256 entrées : frequences[i] contient le nombre d'occurrences de la valeur i.
     */
    private int[] frequences;

    /**
     * Construit une table de fréquences initialement vide (toutes les fréquences à zéro).
     */
    public FrequenceTable() {
        this.frequences = new int[256];
    }

    /**
     * Incrémente de 1 la fréquence de la valeur donnée.
     * Les valeurs hors de la plage [0, 255] sont ignorées.
     *
     * @param valeur la valeur dont la fréquence doit être incrémentée (0 à 255)
     */
    public void incrementer(int valeur) {
        if (valeur >= 0 && valeur < 256) {
            this.frequences[valeur]++;
        }
    }

    /**
     * Renvoie la fréquence d'une valeur donnée.
     * Retourne 0 si la valeur est hors de la plage [0, 255].
     *
     * @param valeur la valeur dont on souhaite connaître la fréquence
     * @return le nombre d'occurrences de la valeur, ou 0 si invalide
     */
    public int getFrequence(int valeur) {
        if (valeur >= 0 && valeur < 256) {
            return this.frequences[valeur];
        }
        return 0;
    }

    /**
     * Renvoie le nombre de valeurs distinctes ayant une fréquence strictement positive.
     *
     * @return le nombre de symboles distincts présents dans la table
     */
    public int getNombreValeursDistinctes() {
        int compte = 0;
        for (int i = 0; i < 256; i++) {
            if (this.frequences[i] > 0) {
                compte++;
            }
        }
        return compte;
    }
}
