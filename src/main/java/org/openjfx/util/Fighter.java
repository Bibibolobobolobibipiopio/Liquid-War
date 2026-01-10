package org.openjfx.util;

import org.openjfx.model.Board;

public class Fighter{
    private Board board;
    private MovementStrategy strategy;
    
    public Fighter(Board board, MovementStrategy strategy){
        this.board = board;
        this.strategy = strategy;
    }
    
    //car le joueur suis la smartStrategy
    public Fighter(Board board){
        this(board, new SmartStrategy());
    }
    
    public void setStrategy(MovementStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void moveFighter(int x, int y, Gradient grad){
        strategy.move(board, x, y, grad);
    }
}