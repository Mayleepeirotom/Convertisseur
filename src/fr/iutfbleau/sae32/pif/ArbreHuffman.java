package fr.iutfbleau.sae32.pif;

import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.Map;

/**
 * La classe <code>ArbreHuffman</code> construit un arbre de Huffman
 * à partir d'une table de fréquences.
 * L'arbre est construit selon l'algorithme de Huffman : à chaque étape,
 * les deux nœuds de plus faibles fréquences sont fusionnés en un nouveau
 * nœud interne dont la fréquence est leur somme, jusqu'à obtenir un seul
 * nœud racine. L'arbre ainsi construit permet de générer des codes binaires
 * optimaux (codes initiaux de Huffman).
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class ArbreHuffman {

    /**
     * Racine de l'arbre de Huffman.
     */
    private NoeudHuffman racine;

    /**
     * Construit l'arbre de Huffman à partir d'une table de fréquences.
     *
     * @param table la table de fréquences des symboles à encoder
     */
    public ArbreHuffman(FrequenceTable table) {
        this.racine = this.construire(table);
    }

    /**
     * Construit l'arbre de Huffman par algorithme de fusion itérative.
     * Une feuille est créée pour chaque valeur dont la fréquence est non nulle,
     * puis les deux nœuds de fréquence minimale sont fusionnés à chaque itération.
     *
     * @param table la table de fréquences
     * @return le nœud racine de l'arbre construit
     */
    private NoeudHuffman construire(FrequenceTable table) {
        PriorityQueue<NoeudHuffman> file = new PriorityQueue<NoeudHuffman>();

        // Créer une feuille pour chaque valeur ayant une fréquence non nulle
        for (int i = 0; i < 256; i++) {
            int freq = table.getFrequence(i);
            if (freq > 0) {
                file.add(new FeuilleHuffman(i, freq));
            }
        }

        if (file.size() == 1) {
            return file.remove();
        }

        // Construire l'arbre en fusionnant les nœuds deux à deux
        while (file.size() > 1) {
            NoeudHuffman gauche = file.remove();
            NoeudHuffman droit = file.remove();
            NoeudInterneHuffman parent = new NoeudInterneHuffman(gauche, droit);
            file.add(parent);
        }

        return file.remove();
    }

    /**
     * Retourne la racine de l'arbre de Huffman.
     *
     * @return le nœud racine
     */
    public NoeudHuffman getRacine() {
        return this.racine;
    }

    /**
     * Génère la table des codes de Huffman initiaux par parcours récursif de l'arbre.
     * Chaque feuille reçoit un code correspondant au chemin parcouru depuis
     * la racine : un 0 pour chaque branche gauche, un 1 pour chaque branche droite.
     *
     * @return une association entre chaque valeur de symbole (0 à 255) et son code de Huffman
     */
    public Map<Integer, CodeHuffman> genererCodes() {
        Map<Integer, CodeHuffman> codes = new HashMap<Integer, CodeHuffman>();
        if (this.racine != null) {
            if (this.racine.estFeuille()) {
                // Cas spécial : un seul symbole, code de longueur 1
                FeuilleHuffman feuille = (FeuilleHuffman) this.racine;
                codes.put(feuille.getValeur(), new CodeHuffman(0, 1));
            } else {
                this.genererCodesRecursif(this.racine, 0, 0, codes);
            }
        }
        return codes;
    }

    /**
     * Parcours récursif de l'arbre pour associer un code à chaque feuille.
     *
     * @param noeud      le nœud courant
     * @param codeActuel la valeur du code binaire accumulé jusqu'à ce nœud
     * @param longueur   la profondeur courante (nombre de bits du code)
     * @param codes      la table en cours de construction
     */
    private void genererCodesRecursif(NoeudHuffman noeud, int codeActuel,
                                      int longueur, Map<Integer, CodeHuffman> codes) {
        if (noeud.estFeuille()) {
            FeuilleHuffman feuille = (FeuilleHuffman) noeud;
            codes.put(feuille.getValeur(), new CodeHuffman(codeActuel, longueur));
        } else {
            NoeudInterneHuffman interne = (NoeudInterneHuffman) noeud;
            // Branche gauche : bit 0
            this.genererCodesRecursif(interne.getGauche(), codeActuel << 1, longueur + 1, codes);
            // Branche droite : bit 1
            this.genererCodesRecursif(interne.getDroit(), (codeActuel << 1) | 1, longueur + 1, codes);
        }
    }
}
