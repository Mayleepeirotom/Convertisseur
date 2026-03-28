package fr.iutfbleau.sae32.pif;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * La classe <code>TableCodesCanoniques</code> stocke les codes canoniques de Huffman
 * pour une composante couleur.
 * Les codes canoniques sont obtenus en réordonnant les codes initiaux selon
 * deux critères : longueur croissante du code, puis valeur croissante du symbole.
 * Les codes sont ensuite réassignés de manière séquentielle en partant de zéro,
 * en décalant à gauche à chaque changement de longueur.
 * Cette forme canonique garantit une représentation compacte et décodable
 * à partir du seul tableau des longueurs.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class TableCodesCanoniques {

    /**
     * Tableau de 256 longueurs : longueurs[i] est la longueur (en bits) du code canonique de la valeur i, ou 0 si absente.
     */
    private int[] longueurs;

    /**
     * Table associant chaque valeur de symbole à son code canonique.
     */
    private Map<Integer, CodeHuffman> codesCanoniques;

    /**
     * Construit la table des codes canoniques à partir des codes initiaux.
     *
     * @param codesInitiaux la table des codes de Huffman non canoniques
     */
    public TableCodesCanoniques(TableCodesInitiaux codesInitiaux) {
        this.longueurs = new int[256];
        this.codesCanoniques = new HashMap<Integer, CodeHuffman>();
        this.genererCodesCanoniques(codesInitiaux);
    }

    /**
     * Génère les codes canoniques à partir des codes initiaux.
     * Les paires (longueur, valeur) sont triées par longueur croissante puis par valeur croissante.
     * Les codes sont ensuite assignés séquentiellement.
     *
     * @param codesInitiaux la table des codes initiaux de Huffman
     */
    private void genererCodesCanoniques(TableCodesInitiaux codesInitiaux) {
        List<PaireLongueurValeur> paires = new ArrayList<PaireLongueurValeur>();

        for (int i = 0; i < 256; i++) {
            CodeHuffman code = codesInitiaux.getCode(i);
            if (code != null) {
                this.longueurs[i] = code.getLongueur();
                paires.add(new PaireLongueurValeur(code.getLongueur(), i));
            } else {
                this.longueurs[i] = 0;
            }
        }

        // Trier par longueur croissante, puis par valeur croissante
        this.trierPaires(paires);

        // Générer les codes canoniques séquentiellement
        if (paires.size() > 0) {
            int codeActuel = 0;
            int longueurPrecedente = paires.get(0).getLongueur();

            for (int i = 0; i < paires.size(); i++) {
                PaireLongueurValeur paire = paires.get(i);

                if (paire.getLongueur() > longueurPrecedente) {
                    codeActuel <<= (paire.getLongueur() - longueurPrecedente);
                    longueurPrecedente = paire.getLongueur();
                }

                this.codesCanoniques.put(paire.getValeur(),
                        new CodeHuffman(codeActuel, paire.getLongueur()));
                codeActuel++;
            }
        }
    }

    /**
     * Trie la liste de paires par longueur croissante, puis par valeur croissante.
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

    /**
     * Renvoie le tableau des longueurs de codes canoniques.
     * La case i contient la longueur du code de la valeur i, ou 0 si la valeur est absente.
     *
     * @return le tableau de 256 longueurs
     */
    public int[] getLongueurs() {
        return this.longueurs;
    }

    /**
     * Renvoie le code canonique associé à la valeur donnée.
     *
     * @param valeur le symbole dont on souhaite le code (0 à 255)
     * @return le code canonique, ou null si absent
     */
    public CodeHuffman getCode(int valeur) {
        return this.codesCanoniques.get(valeur);
    }

    /**
     * Renvoie la table complète des codes canoniques.
     *
     * @return une association entre chaque valeur de symbole et son code canonique
     */
    public Map<Integer, CodeHuffman> getCodesCanoniques() {
        return this.codesCanoniques;
    }
}
