package org.openjfx.player;

import org.openjfx.model.TeamColor;
import org.openjfx.util.Fighter;
import org.openjfx.util.Gradient;
import org.openjfx.view.BoardView;

public class GameController implements Runnable{

    final TeamColor color;
    final Gradient gradient;
    final Player player;
    final BoardView board;

    public GameController(BoardView board, Player player, TeamColor color){
        this.board = board;
        this.player = player;
        this.player.setListener(board);
        this.color = color;
        this.gradient = new Gradient(board.getBoard(), color);
    }

    public GameController(BoardView board, Player player, TeamColor color, Gradient grad){
        this.board = board;
        this.player = player;
        this.player.setListener(board);
        this.color = color;
        this.gradient = grad;
    }

    @Override
    public void run(){
        this.gradient.update((int)(player.getY()/BoardView.pixelSize), (int)(player.getX()/BoardView.pixelSize));
    }

    public TeamColor getColor(){
        return this.color;
    }

    public Gradient getGradient(){
        return this.gradient;
    }
    
}
