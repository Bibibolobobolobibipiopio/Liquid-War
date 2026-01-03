package org.openjfx.model;

public class Particle{

    //valeurs STC
    //un MAX_ENERGY à voir
    public final static int START_ENERGY = 100;
    public final static int TRANSFERABLE_ENERGY = 5;     //qté d'énergie transférable en une update de jeu?
    public final static int MAX_ENERGY = 100;            //qté d'énergie limite pour se faire heal
    public final static int MIN_ENERGY = 30;            //qté à atteindre pour se faire convertir

    private TeamColor color;
    private int energy;

    public Particle(TeamColor color){
        this.color = color;
        this.energy = START_ENERGY;
    }

    public Particle(TeamColor color, int energy){
        this.color = color;
        this.energy = energy;
    }

    //les 3 fonctions suivantes considère qu'on a déjà vérif la couleur de la target
    public void attack(Particle target){
        this.energy += TRANSFERABLE_ENERGY;
        target.energy -= TRANSFERABLE_ENERGY;
        convert(target);
    }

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

    private void convert(Particle target){
        if(target.energy <= MIN_ENERGY){
            target.color = this.color;
        }
    }

    public TeamColor getColor(){
        return this.color;
    }

    public int getEnergy() {
        return energy;
    }
    
}
