package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

/**
 * Interface pour les stratégies de déplacement des combattants.
 */
public interface MovementStrategy{
    /**
     * Effectue un déplacement pour un combattant à la position (x, y) selon la stratégie.
     * @param board le plateau de jeu
     * @param x position x du combattant
     * @param y position y du combattant
     * @param gradient le gradient à suivre
     */
    void move(Board board, int x, int y, Gradient gradient);

    /**
     * Met à jour la cible de la stratégie si besoin.
     * @param board le plateau de jeu
     * @param gradient le gradient à suivre
     * @param myColor la couleur du combattant
     */
    default void updateTarget(Board board, Gradient gradient, TeamColor myColor){}
}