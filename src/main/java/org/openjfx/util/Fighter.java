package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

/**
 * Représente un combattant (bot ou joueur) sur le plateau, contrôlé par une stratégie de déplacement.
 */
public class Fighter{
    /** Le plateau de jeu associé au combattant. */
    private Board board;
    /** La stratégie de déplacement utilisée par ce combattant. */
    private MovementStrategy strategy;
    
    /**
     * Construit un combattant avec un plateau et une stratégie donnés.
     * @param board le plateau de jeu
     * @param strategy la stratégie de déplacement
     */
    public Fighter(Board board, MovementStrategy strategy){
        this.board = board;
        this.strategy = strategy;
    }
    
    /**
     * Construit un combattant joueur (utilise la SmartStrategy en mode joueur).
     * @param board le plateau de jeu
     */
    public Fighter(Board board){
        this(board, new SmartStrategy(true));
    }
    
    /**
     * Change la stratégie de déplacement du combattant.
     * @param strategy la nouvelle stratégie
     */
    public void setStrategy(MovementStrategy strategy) {
        this.strategy = strategy;
    }
    /**
     * Met à jour la cible du bot si possible.
     * @param grad le gradient à suivre
     * @param myColor la couleur du combattant
     */
    public void updateTarget(Gradient grad, TeamColor myColor){
        strategy.updateTarget(board, grad, myColor);
    }

    /**
     * Déplace le combattant à la position (x, y) selon la stratégie et le gradient.
     * @param x la position x
     * @param y la position y
     * @param grad le gradient à suivre
     */
    public void moveFighter(int x, int y, Gradient grad){
        strategy.move(board, x, y, grad);
    }
}