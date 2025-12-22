package org.openjfx.view;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;

import javafx.scene.layout.GridPane;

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
        for(int x = 0; x < board.getGridWidth(); x++){
            for(int y = 0; y < board.getGridHeight(); y++){
                Particle p = board.getParticleAt(x, y);
                ParticleView v = new ParticleView(p);
                this.add(v, x, y);
            }
        }
    }

    public Board getBoard(){
        return board;
    }
}
