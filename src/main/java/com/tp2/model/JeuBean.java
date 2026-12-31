package com.tp2.model;

import java.io.Serializable;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Modèle MVC du jeu du Nombre mystérieux (stocké en portée HttpSession).
 *
 * Remarque de conception :
 * l'état "perdu" n'est pas stocké comme attribut afin d'éviter toute redondance
 * et tout risque d'incohérence. Il est déduit dynamiquement par isPerdu()
 * (accessible en JSP via ${jeuBean.perdu}).
 */
public class JeuBean implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int MIN = 1;
    public static final int MAX = 100;
    public static final int MAX_TENTATIVES_PAR_DEFAUT = 3;

    private int nombreMysterieux;
    private Integer nombreSaisi;
    private int nbTentatives;
    private String message;
    private boolean trouve;
    private int maxTentatives;

    public JeuBean() {
        this.maxTentatives = MAX_TENTATIVES_PAR_DEFAUT;
        reinitialiser();
    }

    /**
     * Constructeur package-private pour les tests unitaires déterministes.
     */
    JeuBean(int nombreMysterieux) {
        this.maxTentatives = MAX_TENTATIVES_PAR_DEFAUT;
        this.nombreMysterieux = nombreMysterieux;
        this.nombreSaisi = null;
        this.nbTentatives = 0;
        this.message = "";
        this.trouve = false;
    }

    /**
     * Démarre ou réinitialise une nouvelle partie.
     */
    public final void reinitialiser() {
        this.nombreMysterieux = ThreadLocalRandom.current().nextInt(MIN, MAX + 1);
        this.nombreSaisi = null;
        this.nbTentatives = 0;
        this.message = "";
        this.trouve = false;
    }

    /**
     * Compare la proposition de l'utilisateur avec le nombre mystérieux,
     * incrémente le compteur de tentatives et met à jour le message d'indice.
     * Sans effet si la partie est déjà terminée (gagnée ou perdue).
     */
    public void verifier(int proposition) {
        if (trouve || isPerdu()) {
            return;
        }

        this.nombreSaisi = proposition;
        this.nbTentatives++;

        if (proposition == this.nombreMysterieux) {
            this.trouve = true;
            this.message = "Félicitations ! Vous avez trouvé le nombre mystérieux.";
        } else if (proposition < this.nombreMysterieux) {
            this.message = "Le nombre que vous avez saisi est plus petit que le nombre recherché";
        } else {
            this.message = "Le nombre que vous avez saisi est plus grand que le nombre recherché";
        }
    }

    /**
     * État dérivé : vrai si le joueur a épuisé ses tentatives sans trouver le nombre.
     * Exposé comme propriété JavaBean en lecture seule (${jeuBean.perdu}).
     */
    public boolean isPerdu() {
        return !trouve && nbTentatives >= maxTentatives;
    }

    public int getNombreMysterieux() {
        return nombreMysterieux;
    }

    public void setNombreMysterieux(int nombreMysterieux) {
        this.nombreMysterieux = nombreMysterieux;
    }

    public Integer getNombreSaisi() {
        return nombreSaisi;
    }

    public void setNombreSaisi(Integer nombreSaisi) {
        this.nombreSaisi = nombreSaisi;
    }

    public int getNbTentatives() {
        return nbTentatives;
    }

    public void setNbTentatives(int nbTentatives) {
        this.nbTentatives = nbTentatives;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isTrouve() {
        return trouve;
    }

    public void setTrouve(boolean trouve) {
        this.trouve = trouve;
    }

    public int getMaxTentatives() {
        return maxTentatives;
    }

    public void setMaxTentatives(int maxTentatives) {
        this.maxTentatives = maxTentatives;
    }
}
