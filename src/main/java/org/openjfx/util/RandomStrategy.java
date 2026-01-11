package org.openjfx.util;

import java.util.Random;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

/**
 * Stratégie de déplacement aléatoire : le bot change régulièrement de cible et se dirige vers une position aléatoire.
 */
public class RandomStrategy extends SmartStrategy{
    
    /** Gradient utilisé pour calculer le chemin vers la cible aléatoire. */
    private Gradient grad;
    /** Dernière fois où la cible a été changée (en ms). */
    private long lastTime = 0; // la derniere fois qu'on a changé de cible
    /** Générateur de nombres aléatoires. */
    private Random rand = new Random();
    /** Plateau de jeu associé. */
    private Board board;

    /**
     * Construit une stratégie aléatoire pour un plateau donné.
     * @param board le plateau de jeu
     */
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

    /**
     * Déplace le bot vers la cible aléatoire, en changeant de cible toutes les 400ms.
     * @param board le plateau de jeu
     * @param x position x du bot
     * @param y position y du bot
     * @param mainGrad le gradient principal
     */
    @Override
    public void move(Board board, int x, int y, Gradient mainGrad){
        // nouvelle cible toutes les 400ms
        if(System.currentTimeMillis() - lastTime > 400){
            updateRandomTarget();
        }
        
        //même algo que smart mais en changeant de cible
        super.move(board, x, y, grad);
    }

    /**
     * Ne fait rien : le bot aléatoire gère sa propre cible.
     * @param board le plateau de jeu
     * @param gradient le gradient
     * @param myColor la couleur du bot
     */
    @Override
    public void updateTarget(Board board, Gradient gradient, TeamColor myColor){
        //ne rien faire car le bot aleatoire gere sa propre cible
    }
    
    /**
     * Met à jour la cible aléatoire du bot et recalcule le gradient.
     */
    private void updateRandomTarget(){
        if(board == null)return;
        
        int targetX = rand.nextInt(board.getGridWidth());
        int targetY = rand.nextInt(board.getGridHeight());

        //le gradient pointe vers la cible aletaoire
        grad.update(targetX, targetY);
        
        lastTime = System.currentTimeMillis();
    }
}