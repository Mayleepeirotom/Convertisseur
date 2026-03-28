package fr.iutfbleau.sae32.convertisseur;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.CardLayout;
import javax.swing.JPanel;

/**
 * La classe <code>ControleurNavigation</code> est le contrôleur de navigation entre les panneaux de la fenêtre convertisseur.
 * Implémente ActionListener pour écouter les boutons de navigation.
 * Lorsqu'un bouton est cliqué, la commande d'action (nom de la carte) est transmise
 * au CardLayout pour afficher le panneau correspondant.
 *
 * @version 1.0
 * @author Sarah et Maylee
 */
public class ControleurNavigation implements ActionListener {

    /**
     * Panneau contenant les différentes vues (cartes) à afficher.
     */
    private JPanel panneauCartes;

    /**
     * Gestionnaire de disposition en cartes permettant de changer de vue.
     */
    private CardLayout cardLayout;

    /**
     * Construit un contrôleur de navigation associé au panneau de cartes et à son gestionnaire de disposition.
     *
     * @param panneauCartes le panneau dont on souhaite changer l'affichage
     * @param cardLayout    le gestionnaire de disposition en cartes du panneau
     */
    public ControleurNavigation(JPanel panneauCartes, CardLayout cardLayout) {
        this.panneauCartes = panneauCartes;
        this.cardLayout = cardLayout;
    }

    /**
     * Affiche la carte dont le nom correspond à la commande d'action de l'événement.
     *
     * @param e l'événement déclenché par le bouton de navigation
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String commande = e.getActionCommand();
        this.cardLayout.show(this.panneauCartes, commande);
    }
}
