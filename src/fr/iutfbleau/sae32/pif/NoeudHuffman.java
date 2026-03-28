package fr.iutfbleau.sae32.pif;

/**
 * La classe abstraite <code>NoeudHuffman</code> représente un nœud de l'arbre de Huffman.
 * Un nœud possède une fréquence et peut être comparé à d'autres
 * nœuds selon cette fréquence (ordre naturel croissant).
 * Les sous-classes concrètes sont <code>FeuilleHuffman</code> et <code>NoeudInterneHuffman</code>.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public abstract class NoeudHuffman implements Comparable<NoeudHuffman> {

    /**
     * Fréquence d'apparition associée à ce nœud.
     * Pour une feuille, c'est la fréquence de la valeur.
     * Pour un nœud interne, c'est la somme des fréquences de ses fils.
     */
    protected int frequence;

    /**
     * Construit un nœud de Huffman avec la fréquence donnée.
     *
     * @param frequence la fréquence associée à ce nœud (doit être positive)
     */
    public NoeudHuffman(int frequence) {
        this.frequence = frequence;
    }

    /**
     * Renvoie la fréquence associée à ce nœud.
     *
     * @return la fréquence du nœud
     */
    public int getFrequence() {
        return this.frequence;
    }

    /**
     * Compare ce nœud à un autre selon leurs fréquences (ordre croissant).
     * Utilisé notamment par PriorityQueue lors de la construction de l'arbre de Huffman.
     *
     * @param autre l'autre nœud à comparer
     * @return une valeur négative, nulle ou positive si la fréquence de ce nœud est respectivement inférieure, égale ou supérieure à celle de l'autre
     */
    @Override
    public int compareTo(NoeudHuffman autre) {
        return this.frequence - autre.frequence;
    }

    /**
     * Indique si ce nœud est une feuille de l'arbre de Huffman.
     *
     * @return true si c'est une feuille, false sinon
     */
    public abstract boolean estFeuille();
}
