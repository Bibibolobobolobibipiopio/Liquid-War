package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

public class Fighter{
    private Board board;
    private MovementStrategy strategy;
    
    public Fighter(Board board, MovementStrategy strategy){
        this.board = board;
        this.strategy = strategy;
    }
    
    //car le joueur suis la smartStrategy
    public Fighter(Board board){
        this(board, new SmartStrategy(true));
    }
    
    public void setStrategy(MovementStrategy strategy) {
        this.strategy = strategy;
    }
    //update la cible si c'est un bot smart
    public void updateTarget(Gradient grad, TeamColor myColor){
        strategy.updateTarget(board, grad, myColor);
    }

    public void moveFighter(int x, int y, Gradient grad){
        strategy.move(board, x, y, grad);
    }
}