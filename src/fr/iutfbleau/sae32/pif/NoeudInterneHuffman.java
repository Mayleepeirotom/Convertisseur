package fr.iutfbleau.sae32.pif;

/**
 * La classe <code>NoeudInterneHuffman</code> représente un nœud interne dans l'arbre de Huffman.
 * Un nœud interne possède deux fils (gauche et droit) et sa fréquence
 * est la somme de celles de ses fils. Il est créé lors de la construction
 * de l'arbre par fusion itérative des nœuds de plus faibles fréquences.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class NoeudInterneHuffman extends NoeudHuffman {

    /**
     * Fils gauche de ce nœud (associé au bit 0).
     */
    private NoeudHuffman gauche;

    /**
     * Fils droit de ce nœud (associé au bit 1).
     */
    private NoeudHuffman droit;

    /**
     * Construit un nœud interne à partir de deux sous-nœuds.
     * La fréquence de ce nœud est calculée comme la somme des fréquences de ses deux fils.
     *
     * @param gauche le fils gauche (associé au bit 0)
     * @param droit  le fils droit (associé au bit 1)
     */
    public NoeudInterneHuffman(NoeudHuffman gauche, NoeudHuffman droit) {
        super(gauche.getFrequence() + droit.getFrequence());
        this.gauche = gauche;
        this.droit = droit;
    }

    /**
     * Renvoie le fils gauche de ce nœud.
     *
     * @return le fils gauche
     */
    public NoeudHuffman getGauche() {
        return this.gauche;
    }

    /**
     * Renvoie le fils droit de ce nœud.
     *
     * @return le fils droit
     */
    public NoeudHuffman getDroit() {
        return this.droit;
    }

    /**
     * Indique que ce nœud n'est pas une feuille.
     *
     * @return false toujours
     */
    @Override
    public boolean estFeuille() {
        return false;
    }
}
