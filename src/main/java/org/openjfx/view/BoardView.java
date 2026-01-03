package org.openjfx.view;

import java.awt.Color;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

public class BoardView extends GridPane{
    private Board board;

    public BoardView(Board board){
        this.board = board;
        initialiseBoard();
    }

    private void initialiseBoard(){
        setMinSize(board.getGridWidth() * 10, board.getGridHeight() * 10);
        setMaxSize(board.getGridWidth() * 10, board.getGridHeight() * 10);
        // setAlignment(Pos.CENTER);
        setGridLinesVisible(true);
        int particuleCount = 0;
        int totalEnergy = 0;
        int redTeam = 0;
        for(int x = 0; x < board.getGridWidth(); x++){
            for(int y = 0; y < board.getGridHeight(); y++){
                StackPane v;
                if(board.isWall(x, y)){
                    v = new StackPane();
                    v.setMinSize(10, 10);
                    v.setMaxSize(10, 10);
                    v.setStyle("-fx-background-color: #222222;");
                }else{
                    Particle p = board.getParticleAt(x, y);
                    v = new ParticleView(p);
                    if(p != null){
                        particuleCount++;
                        totalEnergy += p.getEnergy();
                    }
                }
                this.add(v, y, x);
            }
        }
        System.out.println("Nombre de particules: " + particuleCount);
        System.out.println("Total énergie: " + totalEnergy);
        System.out.println("Total RED: " + redTeam);
    }

    public void update(){
        initialiseBoard();
    }

    public Board getBoard(){
        return board;
    }
}
