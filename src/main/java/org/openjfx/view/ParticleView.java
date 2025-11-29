package org.openjfx.view;


import org.openjfx.model.Particle;

import javafx.scene.layout.StackPane;


public class ParticleView extends StackPane{

    Particle model;
    
    ParticleView(Particle model){
        setMinSize(1, 1);
        setMaxSize(1, 1);
        this.model = model;
        if(model == null){
            setStyle("-fx-background-color: #ffffffff;");
        } else {
            setStyle("-fx-background-color: " + model.color.hex + ";");
        }
    }

    void render(){
        
    }

}
