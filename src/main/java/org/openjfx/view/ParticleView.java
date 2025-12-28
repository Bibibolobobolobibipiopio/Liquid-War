package org.openjfx.view;


import org.openjfx.model.TeamColor;

import org.openjfx.model.Particle;

import javafx.scene.layout.StackPane;


public class ParticleView extends StackPane{

    Particle model;
    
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

    public void update(){
        if(model == null){
            setStyle("-fx-background-color: #ffffffff;");
        } else {
            setStyle(TeamColor.renderedColor(model.getColor().hex, model.getEnergy()));
            // setStyle("-fx-background-color: " + model.getColor().hex + ";");
        }
    }

}
