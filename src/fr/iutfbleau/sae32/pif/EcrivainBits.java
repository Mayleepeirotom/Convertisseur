package fr.iutfbleau.sae32.pif;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * La classe <code>EcrivainBits</code> est l'écrivain de bits vers un flux de sortie binaire.
 * Les bits sont écrits octet par octet, du bit de poids fort (MSB) vers le bit de poids faible (LSB).
 * En fin d'écriture, si le dernier octet n'est pas complet, il est complété par des zéros.
 * Cet écrivain est utilisé par EcrivainPIF pour écrire les pixels compressés dans un fichier PIF.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class EcrivainBits {

    /**
     * Flux de sortie binaire sous-jacent.
     */
    private FileOutputStream flux;

    /**
     * Octet en cours de construction, dont les bits sont accumulés progressivement.
     */
    private int octetCourant;

    /**
     * Nombre de bits déjà écrits dans l'octet courant.
     */
    private int bitsEcrits;

    /**
     * Construit un écrivain de bits à partir d'un flux de sortie.
     *
     * @param flux le flux de sortie vers lequel écrire les bits
     */
    public EcrivainBits(FileOutputStream flux) {
        this.flux = flux;
        this.octetCourant = 0;
        this.bitsEcrits = 0;
    }

    /**
     * Écrit les nbBits bits de poids faible de la valeur dans le flux, du bit de poids fort vers le bit de poids faible.
     * Si le nombre de bits est invalide (hors de la plage [1, 31]), l'appel est ignoré.
     *
     * @param valeur  la valeur entière dont on extrait les bits à écrire
     * @param nbBits  le nombre de bits à écrire (doit être compris entre 1 et 31)
     * @throws IOException en cas d'erreur d'écriture
     */
    public void ecrireBits(int valeur, int nbBits) throws IOException {
        if (nbBits <= 0 || nbBits > 31) {
            return;
        }

        for (int i = nbBits - 1; i >= 0; i--) {
            int bit = (valeur >> i) & 1;

            this.octetCourant = (this.octetCourant << 1) | bit;
            this.bitsEcrits++;

            if (this.bitsEcrits == 8) {
                this.flux.write(this.octetCourant);
                this.octetCourant = 0;
                this.bitsEcrits = 0;
            }
        }
    }

    /**
     * Termine l'écriture en complétant l'octet courant avec des zéros et en le vidant dans le flux si nécessaire.
     * Doit être appelé avant de fermer le flux pour s'assurer que les derniers bits sont écrits.
     *
     * @throws IOException en cas d'erreur d'écriture
     */
    public void terminer() throws IOException {
        if (this.bitsEcrits > 0) {
            // Compléter avec des zéros jusqu'à remplir l'octet
            this.octetCourant <<= (8 - this.bitsEcrits);
            this.flux.write(this.octetCourant);
            this.octetCourant = 0;
            this.bitsEcrits = 0;
        }
    }

    /**
     * Termine l'écriture (via terminer()) puis ferme le flux.
     *
     * @throws IOException en cas d'erreur lors de la terminaison ou de la fermeture
     */
    public void fermer() throws IOException {
        this.terminer();
        this.flux.close();
    }
}
