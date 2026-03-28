package fr.iutfbleau.sae32.pif;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * La classe <code>LecteurBits</code> est un lecteur de bits depuis un flux d'entrée binaire.
 * Les bits sont lus octet par octet, du bit de poids fort (MSB) vers le bit de poids faible (LSB).
 * Ce lecteur est utilisé par LecteurPIF pour décoder les pixels compressés d'un fichier PIF.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class LecteurBits {

    /**
     * Flux d'entrée binaire sous-jacent.
     */
    private FileInputStream flux;

    /**
     * Octet courant en cours de lecture, dont les bits restants sont alignés à gauche.
     */
    private int octetCourant;

    /**
     * Nombre de bits encore disponibles dans l'octet courant.
     */
    private int bitsRestants;

    /**
     * Construit un lecteur de bits à partir d'un flux d'entrée.
     *
     * @param flux le flux d'entrée depuis lequel lire les bits
     */
    public LecteurBits(FileInputStream flux) {
        this.flux = flux;
        this.octetCourant = 0;
        this.bitsRestants = 0;
    }

    /**
     * Lit n bits consécutifs depuis le flux et les renvoie sous forme d'entier (bits de poids fort en premier).
     * Retourne -1 si la fin du flux est atteinte avant d'avoir pu lire les n bits demandés,
     * ou si n est invalide (hors de la plage [1, 31]).
     *
     * @param n le nombre de bits à lire (doit être compris entre 1 et 31)
     * @return la valeur entière des n bits lus, ou -1 en cas d'erreur ou de fin de flux
     * @throws IOException en cas d'erreur de lecture
     */
    public int lireBits(int n) throws IOException {
        if (n <= 0 || n > 31) {
            return -1;
        }

        int resultat = 0;

        for (int i = 0; i < n; i++) {
            if (this.bitsRestants == 0) {
                int octet = this.flux.read();
                if (octet == -1) {
                    return -1;
                }
                this.octetCourant = octet;
                this.bitsRestants = 8;
            }

            // Lire le bit de poids fort de l'octet courant
            int bit = (this.octetCourant >> 7) & 1;
            resultat = (resultat << 1) | bit;

            this.octetCourant <<= 1;
            this.bitsRestants--;
        }

        return resultat;
    }

    /**
     * Ferme le flux d'entrée sous-jacent.
     *
     * @throws IOException en cas d'erreur lors de la fermeture
     */
    public void fermer() throws IOException {
        this.flux.close();
    }
}
