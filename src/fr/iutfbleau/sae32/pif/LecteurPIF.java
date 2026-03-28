package fr.iutfbleau.sae32.pif;

import java.io.FileInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

/**
 * La classe <code>LecteurPIF</code> est un lecteur de fichiers au format PIF (Pauvre Image Format).
 * Un fichier PIF contient : un en-tête de 4 octets (largeur et hauteur de l'image,
 * 2 octets chacun, non signés) ; 768 octets de tables de longueurs de codes canoniques
 * (256 octets par composante R, V, B) ; les pixels compressés en Huffman canonique,
 * composante par composante (R puis V puis B pour chaque pixel, bit à bit).
 * La méthode statique lire() reconstruit une BufferedImage à partir d'un tel fichier.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class LecteurPIF {

    /**
     * Constructeur privé : cette classe n'est pas instanciable.
     */
    private LecteurPIF() {}

    /**
     * Lit un fichier PIF et renvoie l'image décodée.
     *
     * @param cheminFichier le chemin absolu ou relatif du fichier PIF à lire
     * @return l'image décompressée
     * @throws IOException en cas d'erreur d'accès au fichier ou de format invalide
     */
    public static BufferedImage lire(String cheminFichier) throws IOException {
        FileInputStream fis = new FileInputStream(cheminFichier);
        DataInputStream dis = new DataInputStream(fis);

        int largeur = dis.readUnsignedShort();
        int hauteur = dis.readUnsignedShort();

        int[] longueursRouge = new int[256];
        int[] longueursVert  = new int[256];
        int[] longueursBleu  = new int[256];

        for (int i = 0; i < 256; i++) {
            longueursRouge[i] = dis.readUnsignedByte();
        }
        for (int i = 0; i < 256; i++) {
            longueursVert[i] = dis.readUnsignedByte();
        }
        for (int i = 0; i < 256; i++) {
            longueursBleu[i] = dis.readUnsignedByte();
        }

        dis.close();

        Map<String, Integer> tableRouge = construireTableDecodage(longueursRouge);
        Map<String, Integer> tableVert  = construireTableDecodage(longueursVert);
        Map<String, Integer> tableBleu  = construireTableDecodage(longueursBleu);

        // Lire et décoder les pixels
        BufferedImage image = new BufferedImage(largeur, hauteur, BufferedImage.TYPE_INT_RGB);
        fis = new FileInputStream(cheminFichier);
        fis.skip(4 + 768); // sauter l'en-tête et les tables de longueurs
        LecteurBits lecteur = new LecteurBits(fis);

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                int rouge = decoderValeur(lecteur, tableRouge, longueursRouge);
                int vert  = decoderValeur(lecteur, tableVert,  longueursVert);
                int bleu  = decoderValeur(lecteur, tableBleu,  longueursBleu);

                int rgb = (rouge << 16) | (vert << 8) | bleu;
                image.setRGB(x, y, rgb);
            }
        }

        lecteur.fermer();
        return image;
    }

    /**
     * Construit la table de décodage canonique pour une composante couleur.
     * La table associe chaque chaîne de bits (code binaire sous forme textuelle) à sa valeur de symbole correspondante.
     *
     * @param longueurs tableau de 256 longueurs de codes canoniques (0 = absent)
     * @return une association chaîne binaire -> valeur de symbole
     */
    private static Map<String, Integer> construireTableDecodage(int[] longueurs) {
        Map<String, Integer> table = new HashMap<String, Integer>();

        int[] valeursTriees = new int[256];
        int compte = 0;

        // Trier les valeurs par longueur croissante
        for (int longueur = 1; longueur <= 32; longueur++) {
            for (int valeur = 0; valeur < 256; valeur++) {
                if (longueurs[valeur] == longueur) {
                    valeursTriees[compte++] = valeur;
                }
            }
        }

        if (compte > 0) {
            int codeActuel = 0;
            int longueurPrecedente = longueurs[valeursTriees[0]];

            for (int i = 0; i < compte; i++) {
                int valeur   = valeursTriees[i];
                int longueur = longueurs[valeur];

                if (longueur > longueurPrecedente) {
                    codeActuel <<= (longueur - longueurPrecedente);
                    longueurPrecedente = longueur;
                }

                String codeBits = "";
                for (int j = longueur - 1; j >= 0; j--) {
                    codeBits += (codeActuel >> j) & 1;
                }

                table.put(codeBits, valeur);
                codeActuel++;
            }
        }

        return table;
    }

    /**
     * Décode une valeur de symbole en lisant les bits un à un depuis le LecteurBits jusqu'à trouver une correspondance dans la table.
     *
     * @param lecteur  le lecteur de bits positionné sur le prochain bit à lire
     * @param table    la table de décodage (chaîne binaire -> valeur)
     * @param longueurs le tableau des longueurs de codes pour déterminer la longueur maximale de code à lire
     * @return la valeur décodée, ou 0 si aucune correspondance n'est trouvée
     * @throws IOException en cas d'erreur de lecture
     */
    private static int decoderValeur(LecteurBits lecteur, Map<String, Integer> table,
                                     int[] longueurs) throws IOException {
        String code = "";
        int longueurMax = 0;

        for (int i = 0; i < 256; i++) {
            if (longueurs[i] > longueurMax) {
                longueurMax = longueurs[i];
            }
        }

        for (int i = 0; i < longueurMax; i++) {
            int bit = lecteur.lireBits(1);
            if (bit == -1) {
                return 0;
            }
            code += bit;

            Integer valeur = table.get(code);
            if (valeur != null) {
                return valeur;
            }
        }

        return 0;
    }
}
