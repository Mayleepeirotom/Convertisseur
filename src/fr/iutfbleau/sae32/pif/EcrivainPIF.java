package fr.iutfbleau.sae32.pif;

import java.io.FileOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.awt.image.BufferedImage;

/**
 * La classe <code>EcrivainPIF</code> est l'écrivain de fichiers au format PIF (Pauvre Image Format).
 * Un fichier PIF est structuré de la manière suivante : 4 octets d'en-tête
 * (largeur et hauteur de l'image, 2 octets non signés chacun) ; 768 octets
 * de tables de longueurs de codes canoniques (256 octets par composante R, V, B) ;
 * les pixels compressés bit à bit avec les codes canoniques de Huffman
 * (R puis V puis B pour chaque pixel, ligne par ligne).
 * Cette classe fournit deux méthodes statiques : genererDonneesCompletes()
 * pour analyser l'image et ecrire() pour produire le fichier PIF.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class EcrivainPIF {

    /**
     * Constructeur privé : cette classe n'est pas instanciable.
     */
    private EcrivainPIF() {}

    /**
     * Calcule les tables de fréquences des trois composantes couleur d'une image.
     * Contrairement à genererDonneesCompletes(), cette méthode ne lève jamais d'exception :
     * elle fonctionne même si une composante ne contient qu'une seule valeur distincte.
     *
     * @param image l'image source à analyser
     * @return tableau de 3 tables de fréquences (indices 0=rouge, 1=vert, 2=bleu)
     */
    public static FrequenceTable[] genererFrequences(BufferedImage image) {
        int largeur = image.getWidth();
        int hauteur = image.getHeight();

        FrequenceTable freqRouge = new FrequenceTable();
        FrequenceTable freqVert  = new FrequenceTable();
        FrequenceTable freqBleu  = new FrequenceTable();

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                int rgb = image.getRGB(x, y);
                freqRouge.incrementer((rgb >> 16) & 0xFF);
                freqVert.incrementer((rgb >> 8)  & 0xFF);
                freqBleu.incrementer(rgb          & 0xFF);
            }
        }

        FrequenceTable[] frequences = {freqRouge, freqVert, freqBleu};
        return frequences;
    }

    /**
     * Analyse une image et génère les données de Huffman complètes (fréquences, codes initiaux et codes canoniques)
     * pour les trois composantes couleur.
     * Lève une IllegalArgumentException si l'une des composantes ne contient qu'une seule valeur distincte,
     * car l'encodage de Huffman n'est pas applicable dans ce cas.
     *
     * @param image l'image source à analyser
     * @return un agrégat regroupant les tables R, V, B
     * @throws IllegalArgumentException si une composante est monochrome
     */
    public static DonneesAnalyse genererDonneesCompletes(BufferedImage image)
            throws IllegalArgumentException {

        FrequenceTable[] frequences = genererFrequences(image);
        FrequenceTable freqRouge = frequences[0];
        FrequenceTable freqVert  = frequences[1];
        FrequenceTable freqBleu  = frequences[2];

        if (freqRouge.getNombreValeursDistinctes() == 1) {
            throw new IllegalArgumentException(
                "La composante rouge ne contient qu'une seule valeur. Conversion impossible.");
        }
        if (freqVert.getNombreValeursDistinctes() == 1) {
            throw new IllegalArgumentException(
                "La composante verte ne contient qu'une seule valeur. Conversion impossible.");
        }
        if (freqBleu.getNombreValeursDistinctes() == 1) {
            throw new IllegalArgumentException(
                "La composante bleue ne contient qu'une seule valeur. Conversion impossible.");
        }

        ArbreHuffman arbreRouge = new ArbreHuffman(freqRouge);
        ArbreHuffman arbreVert  = new ArbreHuffman(freqVert);
        ArbreHuffman arbreBleu  = new ArbreHuffman(freqBleu);

        TableCodesInitiaux tableInitRouge = new TableCodesInitiaux(arbreRouge.genererCodes());
        TableCodesInitiaux tableInitVert  = new TableCodesInitiaux(arbreVert.genererCodes());
        TableCodesInitiaux tableInitBleu  = new TableCodesInitiaux(arbreBleu.genererCodes());

        TableCodesCanoniques tableCanRouge = new TableCodesCanoniques(tableInitRouge);
        TableCodesCanoniques tableCanVert  = new TableCodesCanoniques(tableInitVert);
        TableCodesCanoniques tableCanBleu  = new TableCodesCanoniques(tableInitBleu);

        TableCodesInitiaux[]   codesInitiaux   = {tableInitRouge, tableInitVert, tableInitBleu};
        TableCodesCanoniques[] codesCanoniques = {tableCanRouge, tableCanVert, tableCanBleu};

        return new DonneesAnalyse(frequences, codesInitiaux, codesCanoniques);
    }


    /**
     * Compresse une image au format PIF et l'écrit dans le fichier spécifié.
     * L'image est d'abord analysée via genererDonneesCompletes(), puis les tables de longueurs
     * et les pixels encodés sont écrits dans le fichier.
     *
     * @param image         l'image source à compresser
     * @param cheminFichier le chemin du fichier de sortie (sera créé ou écrasé)
     * @throws IOException              en cas d'erreur d'écriture
     * @throws IllegalArgumentException si une composante de l'image est monochrome
     */
    public static void ecrire(BufferedImage image, String cheminFichier)
            throws IOException, IllegalArgumentException {

        DonneesAnalyse donnees = genererDonneesCompletes(image);

        TableCodesCanoniques tableCanRouge = donnees.getCodesCanoniques()[0];
        TableCodesCanoniques tableCanVert  = donnees.getCodesCanoniques()[1];
        TableCodesCanoniques tableCanBleu  = donnees.getCodesCanoniques()[2];

        int largeur = image.getWidth();
        int hauteur = image.getHeight();

        FileOutputStream fos = new FileOutputStream(cheminFichier);
        DataOutputStream dos = new DataOutputStream(fos);

        dos.writeShort(largeur);
        dos.writeShort(hauteur);

        ecrireTableLongueurs(dos, tableCanRouge.getLongueurs());
        ecrireTableLongueurs(dos, tableCanVert.getLongueurs());
        ecrireTableLongueurs(dos, tableCanBleu.getLongueurs());

        // Vider le DataOutputStream dans fos sans fermer le flux sous-jacent
        dos.flush();

        // Écrire les pixels compressés sur le même flux (EcrivainBits accepte OutputStream)
        EcrivainBits ecrivain = new EcrivainBits(fos);

        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                int rgb   = image.getRGB(x, y);
                int rouge = (rgb >> 16) & 0xFF;
                int vert  = (rgb >> 8)  & 0xFF;
                int bleu  = rgb         & 0xFF;

                CodeHuffman codeRouge = tableCanRouge.getCode(rouge);
                CodeHuffman codeVert  = tableCanVert.getCode(vert);
                CodeHuffman codeBleu  = tableCanBleu.getCode(bleu);

                if (codeRouge != null) {
                    ecrivain.ecrireBits(codeRouge.getCode(), codeRouge.getLongueur());
                }
                if (codeVert != null) {
                    ecrivain.ecrireBits(codeVert.getCode(), codeVert.getLongueur());
                }
                if (codeBleu != null) {
                    ecrivain.ecrireBits(codeBleu.getCode(), codeBleu.getLongueur());
                }
            }
        }

        ecrivain.fermer();
    }

    /**
     * Écrit un tableau de 256 longueurs de codes dans le flux de sortie, un octet par longueur.
     *
     * @param dos       le flux de sortie formaté
     * @param longueurs le tableau de 256 longueurs à écrire
     * @throws IOException en cas d'erreur d'écriture
     */
    private static void ecrireTableLongueurs(DataOutputStream dos, int[] longueurs)
            throws IOException {
        for (int i = 0; i < 256; i++) {
            dos.writeByte(longueurs[i]);
        }
    }
}
