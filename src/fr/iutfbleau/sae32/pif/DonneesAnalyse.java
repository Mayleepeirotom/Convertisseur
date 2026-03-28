package fr.iutfbleau.sae32.pif;

/**
 * La classe <code>DonneesAnalyse</code> est l'agrégat regroupant les données d'analyse de Huffman pour les trois composantes couleur (rouge, vert, bleu) d'une image.
 * Un objet DonneesAnalyse centralise les trois tables de fréquences,
 * les trois tables de codes initiaux et les trois tables de codes canoniques
 * produites lors de l'analyse d'une image avant compression PIF.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class DonneesAnalyse {

    /**
     * Tables de fréquences pour les composantes rouge (indice 0), vert (indice 1) et bleu (indice 2).
     */
    private FrequenceTable[] frequences;

    /**
     * Tables de codes initiaux de Huffman pour les composantes rouge (0), vert (1) et bleu (2).
     */
    private TableCodesInitiaux[] codesInitiaux;

    /**
     * Tables de codes canoniques de Huffman pour les composantes rouge (0), vert (1) et bleu (2).
     */
    private TableCodesCanoniques[] codesCanoniques;

    /**
     * Construit un agrégat de données d'analyse.
     *
     * @param frequences      tableau de 3 tables de fréquences (R, V, B)
     * @param codesInitiaux   tableau de 3 tables de codes initiaux (R, V, B)
     * @param codesCanoniques tableau de 3 tables de codes canoniques (R, V, B)
     */
    public DonneesAnalyse(FrequenceTable[] frequences,
                         TableCodesInitiaux[] codesInitiaux,
                         TableCodesCanoniques[] codesCanoniques) {
        this.frequences = frequences;
        this.codesInitiaux = codesInitiaux;
        this.codesCanoniques = codesCanoniques;
    }

    /**
     * Renvoie les tables de fréquences des trois composantes couleur.
     *
     * @return tableau de 3 tables de fréquences (indices 0=rouge, 1=vert, 2=bleu)
     */
    public FrequenceTable[] getFrequences() {
        return this.frequences;
    }

    /**
     * Renvoie les tables de codes initiaux de Huffman des trois composantes.
     *
     * @return tableau de 3 tables de codes initiaux (indices 0=rouge, 1=vert, 2=bleu)
     */
    public TableCodesInitiaux[] getCodesInitiaux() {
        return this.codesInitiaux;
    }

    /**
     * Renvoie les tables de codes canoniques de Huffman des trois composantes.
     *
     * @return tableau de 3 tables de codes canoniques (indices 0=rouge, 1=vert, 2=bleu)
     */
    public TableCodesCanoniques[] getCodesCanoniques() {
        return this.codesCanoniques;
    }
}
