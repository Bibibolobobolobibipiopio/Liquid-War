package org.openjfx.view;


import org.openjfx.model.TeamColor;

import org.openjfx.model.Particle;

import javafx.scene.layout.StackPane;



/**
 * Vue JavaFX représentant une particule sur le plateau de jeu.
 * Permet d'afficher la couleur et l'énergie de la particule.
 */
public class ParticleView extends StackPane{

    /** Modèle de la particule associée à cette vue. */
    Particle model;

    /**
     * Construit la vue d'une particule à partir de son modèle.
     * @param model la particule à afficher (peut être null pour une case vide)
     */
    ParticleView(Particle model){
        setMinSize(10, 10);
        setMaxSize(10, 10);
        this.model = model;
        if(model == null){
            setStyle("-fx-background-color: #ffffffff;");
        } else {
            setStyle(TeamColor.renderedColor(model.getColor().hex, model.getEnergy()));
            // setStyle("-fx-background-color: " + model.getColor().hex + ";");
        }
    }

    /**
     * Met à jour l'affichage de la particule (couleur et énergie).
     */
    public void update(){
        if(model == null){
            setStyle("-fx-background-color: #ffffffff;");
        } else {
            setStyle(TeamColor.renderedColor(model.getColor().hex, model.getEnergy()));
            // setStyle("-fx-background-color: " + model.getColor().hex + ";");
        }
    }

}
