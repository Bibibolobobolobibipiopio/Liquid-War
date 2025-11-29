package org.openjfx.view;

import org.openjfx.model.Particle;

import javafx.scene.layout.GridPane;

public class Board extends GridPane{

    public Particle tab[][];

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
    
    public Particle getParticleAt(int x, int y){
        if(x >=0 && x < getGridWidth() && y >=0 && y <getGridHeight()){
            return tab[x][y];
        }
        return null;
    }

    public int getGridWidth(){
        return tab.length;
    }
    
    public int getGridHeight(){
        if(tab != null && tab.length >0){
            System.out.println("tab pas null");
            return tab[0].length;
        }else{
            return 0;
        }
    }
}
