package org.openjfx.util;

import java.util.Random;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

public class RandomStrategy extends SmartStrategy{
    
    private Gradient grad;
    private long lastTime = 0; // la derniere fois qu'on a changé de cible
    private Random rand = new Random();
    private Board board;

    public RandomStrategy(Board board){
        super();
        this.board = board;
        this.grad = new Gradient(board, TeamColor.BLUE);
        updateRandomTarget();
    }

    public RandomStrategy(){
        super();
        updateRandomTarget();
    }

    @Override
    public void move(Board board, int x, int y, Gradient mainGrad){
        //nouvelle cible toutes les 300ms
        if(System.currentTimeMillis() - lastTime > 300){
            updateRandomTarget();
        }
        
        //même algo que smart mais en changeant de cible
        super.move(board, x, y, grad);
    }

    @Override
    public void updateTarget(Board board, Gradient gradient, TeamColor myColor){
        //ne rien faire car le bot aleatoire gere sa propre cible
    }
    
    private void updateRandomTarget(){
        if(board == null)return;
        
        int targetX = rand.nextInt(board.getGridWidth());
        int targetY = rand.nextInt(board.getGridHeight());

        //le gradient pointe vers la cible aletaoire
        grad.update(targetX, targetY);
        
        lastTime = System.currentTimeMillis();
    }
}