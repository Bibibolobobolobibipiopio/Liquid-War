package org.openjfx.view;

import org.openjfx.model.Particle;

import javafx.scene.layout.GridPane;

public class Board extends GridPane{

    Particle tab[][];

    public Board(Particle tab[][]){
        this.tab = tab;
        setMinSize(400, 400);
        setMaxSize(400, 400);
        // setAlignment(Pos.CENTER);
        setGridLinesVisible(true);
        for(int x = 0; x < 400; x++){
            for(int y = 0; y < 400; y++){
                ParticleView v = new ParticleView(tab[x][y]);
                this.add(v, x, y);
            }
        }
    }
    
}
