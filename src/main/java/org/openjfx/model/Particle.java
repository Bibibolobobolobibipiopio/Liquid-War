package org.openjfx.model;


/**
 * Représente une particule sur le plateau, avec une couleur et une énergie.
 * Les particules peuvent attaquer, régénérer et être converties.
 */
public class Particle{

    //valeurs STC
    //un MAX_ENERGY à voir

    /**
     * Énergie initiale pour une nouvelle particule.
     */
    public final static int START_ENERGY = 100;
    /**
     * Quantité d'énergie transférable en une mise à jour du jeu.
     */
    public final static int TRANSFERABLE_ENERGY = 5;
    /**
     * Énergie maximale qu'une particule peut avoir (pour la régénération).
     */
    public final static int MAX_ENERGY = 100;
    /**
     * Énergie minimale avant qu'une particule puisse être convertie.
     */
    public final static int MIN_ENERGY = 30;


    /**
     * Couleur de la particule (équipe).
     */
    private TeamColor color;
    /**
     * Énergie actuelle de la particule.
     */
    private int energy;


    /**
     * Construit une particule avec la couleur donnée et l'énergie de départ par défaut.
     * @param color la couleur de l'équipe
     */
    public Particle(TeamColor color){
        this.color = color;
        this.energy = START_ENERGY;
    }


    /**
     * Construit une particule avec la couleur donnée et l'énergie donnée.
     * @param color la couleur de l'équipe
     * @param energy l'énergie initiale
     */
    public Particle(TeamColor color, int energy){
        this.color = color;
        this.energy = energy;
    }

    //les 3 fonctions suivantes considère qu'on a déjà vérif la couleur de la target

    /**
     * Attaque une autre particule, transférant de l'énergie et la convertissant éventuellement.
     * @param target la particule à attaquer
     */
    public void attack(Particle target){
        this.energy += TRANSFERABLE_ENERGY;
        target.energy -= TRANSFERABLE_ENERGY;
        convert(target);
    }


    /**
     * Soigne une autre particule en transférant de l'énergie, jusqu'au maximum autorisé.
     * @param target la particule à soigner
     */
    public void regen(Particle target){
        if(target.energy >= MAX_ENERGY) return;
        if(this.energy > MIN_ENERGY){
            int toCheck = MAX_ENERGY - target.energy + TRANSFERABLE_ENERGY;
            if(toCheck < 0){
                target.energy += TRANSFERABLE_ENERGY + toCheck;
                this.energy -= TRANSFERABLE_ENERGY - toCheck;
            } else {
                target.energy += TRANSFERABLE_ENERGY;
                this.energy -= TRANSFERABLE_ENERGY;
            }
        }
    }


    /**
     * Convertit la particule cible à la couleur de cette particule si son énergie est suffisamment basse.
     * @param target la particule à convertir éventuellement
     */
    private void convert(Particle target){
        if(target.energy <= MIN_ENERGY){
            target.color = this.color;
        }
    }


    /**
     * Récupère la couleur de cette particule.
     * @return la couleur de l'équipe
     */
    public TeamColor getColor(){
        return this.color;
    }

    /**
     * Récupère l'énergie actuelle de cette particule.
     * @return la valeur d'énergie
     */
    public int getEnergy() {
        return energy;
    }
    
}
