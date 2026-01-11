package org.openjfx.util;

import org.openjfx.model.Board;

/**
 * Stratégie de déplacement fixe : le combattant ne bouge jamais.
 */
public class FixedStrategy implements MovementStrategy{

    /**
     * Ne fait rien : le combattant reste immobile.
     * @param board le plateau de jeu
     * @param x position x du combattant
     * @param y position y du combattant
     * @param gradient le gradient
     */
    @Override
    public void move(Board board, int x, int y, Gradient gradient){
        //est immobile
    }
}