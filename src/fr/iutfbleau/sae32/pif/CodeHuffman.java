package fr.iutfbleau.sae32.pif;

/**
 * La classe <code>CodeHuffman</code> représente un code de Huffman
 * sous la forme d'un entier et de sa longueur en bits.
 * Les bits significatifs sont stockés dans les bits de poids fort de l'entier code.
 * La longueur indique combien de bits constituent réellement le code.
 * Par exemple, le code binaire 101 de longueur 3 est stocké comme code = 5 (soit 0b101), longueur = 3.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class CodeHuffman {

    /**
     * Valeur entière représentant le code binaire.
     * Les bits significatifs sont alignés à gauche (bits de poids fort).
     */
    private int code;

    /**
     * Nombre de bits significatifs dans le code.
     * Indique combien de bits du champ code sont réellement utilisés.
     */
    private int longueur;

    /**
     * Construit un code de Huffman avec la valeur entière et la longueur
     * données.
     *
     * @param code     la valeur entière du code binaire
     * @param longueur le nombre de bits significatifs du code
     */
    public CodeHuffman(int code, int longueur) {
        this.code = code;
        this.longueur = longueur;
    }

    /**
     * Renvoie le nombre de bits significatifs de ce code.
     *
     * @return la longueur du code en bits
     */
    public int getLongueur() {
        return this.longueur;
    }

    /**
     * Renvoie la valeur entière brute de ce code.
     *
     * @return la valeur entière du code binaire
     */
    public int getCode() {
        return this.code;
    }

    /**
     * Renvoie le bit à la position donnée (0 étant le bit de poids fort).
     * Retourne 0 si la position est hors de la plage valide.
     *
     * @param position la position du bit (0 = MSB, longueur - 1 = LSB)
     * @return 1 ou 0 selon la valeur du bit à cette position, ou 0 si la position est invalide
     */
    public int getBit(int position) {
        if (position < 0 || position >= this.longueur) {
            return 0;
        }
        int masque = 1 << (this.longueur - 1 - position);
        return (this.code & masque) != 0 ? 1 : 0;
    }

    /**
     * Renvoie une représentation textuelle du code binaire.
     * Par exemple, "101" pour un code de longueur 3 avec valeur 5.
     *
     * @return la chaîne de caractères composée de '0' et '1' représentant le code, ou une chaîne vide si la longueur est nulle
     */
    @Override
    public String toString() {
        if (this.longueur == 0) {
            return "";
        }
        String resultat = "";
        for (int i = 0; i < this.longueur; i++) {
            resultat += this.getBit(i);
        }
        return resultat;
    }
}
