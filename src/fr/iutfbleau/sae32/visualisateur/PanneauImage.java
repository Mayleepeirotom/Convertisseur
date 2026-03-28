package fr.iutfbleau.sae32.visualisateur;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseEvent;
import java.awt.Dimension;

/**
 * La classe <code>PanneauImage</code> est un panneau d'affichage d'une image avec prise en charge du glissement à la souris.
 * Si l'image est plus petite que le panneau, elle est centrée. Si elle est plus grande,
 * l'utilisateur peut la faire défiler en cliquant et en glissant avec le bouton gauche.
 * Ce panneau implémente MouseListener et MouseMotionListener pour gérer les interactions de glissement.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class PanneauImage extends JPanel implements MouseListener, MouseMotionListener {

    /**
     * Image à afficher dans ce panneau.
     */
    private BufferedImage image;

    /**
     * Décalage horizontal courant (en pixels) lors du glissement de l'image.
     */
    private int offsetX;

    /**
     * Décalage vertical courant (en pixels) lors du glissement de l'image.
     */
    private int offsetY;

    /**
     * Coordonnée X de départ lors d'un glissement à la souris.
     */
    private int dragStartX;

    /**
     * Coordonnée Y de départ lors d'un glissement à la souris.
     */
    private int dragStartY;

    /**
     * Indique si un glissement est en cours.
     */
    private boolean enGlissement;

    /**
     * Construit un panneau affichant l'image donnée.
     * Enregistre ce panneau comme écouteur de souris. La taille préférée est fixée
     * aux dimensions de l'image pour permettre à pack() de dimensionner correctement la fenêtre.
     * Le panneau s'adaptera ensuite à la taille de la fenêtre grâce au BorderLayout.
     *
     * @param image l'image à afficher (ne doit pas être null)
     */
    public PanneauImage(BufferedImage image) {
        super();
        this.image = image;
        this.offsetX = 0;
        this.offsetY = 0;
        this.enGlissement = false;

        this.addMouseListener(this);
        this.addMouseMotionListener(this);

        // Taille préférée égale à la taille de l'image pour pack()
        this.setPreferredSize(new Dimension(image.getWidth(), image.getHeight()));
    }

    /**
     * Dessine l'image dans le panneau.
     * L'image est centrée si elle est plus petite que le panneau ; sinon, elle est décalée
     * selon les valeurs de offsetX et offsetY (glissement par l'utilisateur).
     *
     * @param pinceau le contexte graphique fourni par Swing
     */
    @Override
    protected void paintComponent(Graphics pinceau) {
        super.paintComponent(pinceau);

        Graphics secondPinceau = pinceau.create();

        if (this.isOpaque()) {
            secondPinceau.setColor(this.getBackground());
            secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
        }

        int largeurPanel  = this.getWidth();
        int hauteurPanel  = this.getHeight();
        int largeurImage  = this.image.getWidth();
        int hauteurImage  = this.image.getHeight();

        if (largeurImage <= largeurPanel && hauteurImage <= hauteurPanel) {
            // Image plus petite que le panneau : centrage
            // Réinitialiser les offsets pour éviter un décalage résiduel
            this.offsetX = 0;
            this.offsetY = 0;
            int x = (largeurPanel - largeurImage) / 2;
            int y = (hauteurPanel - hauteurImage) / 2;
            secondPinceau.drawImage(this.image, x, y, this);
        } else {
            // Image plus grande : affichage avec décalage de glissement
            int maxOffsetX = Math.max(0, largeurImage - largeurPanel);
            int maxOffsetY = Math.max(0, hauteurImage - hauteurPanel);

            this.offsetX = Math.max(0, Math.min(this.offsetX, maxOffsetX));
            this.offsetY = Math.max(0, Math.min(this.offsetY, maxOffsetY));

            secondPinceau.drawImage(this.image, -this.offsetX, -this.offsetY, this);
        }
    }

    /**
     * Mémorise la position de départ du glissement et active le mode glissement uniquement si le bouton gauche de la souris est utilisé.
     *
     * @param e l'événement souris associé au clic
     */
    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            this.dragStartX = e.getX();
            this.dragStartY = e.getY();
            this.enGlissement = true;
        }
    }

    /**
     * Désactive le mode glissement lors du relâchement du bouton souris.
     *
     * @param e l'événement souris associé au relâchement
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        this.enGlissement = false;
    }

    /**
     * Met à jour le décalage de l'image lors d'un glissement et déclenche le rafraîchissement de l'affichage.
     * Le glissement n'est effectif que si l'image est plus grande que le panneau.
     *
     * @param e l'événement souris associé au déplacement
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        if (this.enGlissement) {
            int largeurPanel = this.getWidth();
            int hauteurPanel = this.getHeight();
            int largeurImage = this.image.getWidth();
            int hauteurImage = this.image.getHeight();

            // Ne glisser que si l'image dépasse effectivement le panneau
            if (largeurImage > largeurPanel || hauteurImage > hauteurPanel) {
                int deltaX = this.dragStartX - e.getX();
                int deltaY = this.dragStartY - e.getY();

                this.offsetX += deltaX;
                this.offsetY += deltaY;

                this.dragStartX = e.getX();
                this.dragStartY = e.getY();

                this.repaint();
            }
        }
    }

    /**
     * Non utilisé. Requis par l'interface MouseListener.
     *
     * @param e l'événement souris
     */
    @Override
    public void mouseClicked(MouseEvent e) {}

    /**
     * Non utilisé. Requis par l'interface MouseListener.
     *
     * @param e l'événement souris
     */
    @Override
    public void mouseEntered(MouseEvent e) {}

    /**
     * Non utilisé. Requis par l'interface MouseListener.
     *
     * @param e l'événement souris
     */
    @Override
    public void mouseExited(MouseEvent e) {}

    /**
     * Non utilisé. Requis par l'interface MouseMotionListener.
     *
     * @param e l'événement souris
     */
    @Override
    public void mouseMoved(MouseEvent e) {}
}
