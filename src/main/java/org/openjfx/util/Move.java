package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.Direction;
import org.openjfx.model.Position;

/**
 * Permet de déterminer le déplacement dans une direction donnée selon le gradient.
 */
public class Move {

    /** Le gradient utilisé pour évaluer les déplacements. */
    private Gradient grad;
    /** Le plateau de jeu associé. */
    private Board board;

    /**
     * Constructeur gradient.
     * @param grad le gradient à utiliser
     */
    public Move(Gradient grad){
        this.grad = grad;
        this.board = grad.getBoard();
    }

    /**
     * Vrai si la direction mène directement à la cible (score 0).
     * @param dir la direction à tester
     * @param pos la position de départ
     * @return vrai si c'est la direction principale
     */
    public boolean isMainDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] == 0;
    }

    /**
     * Vrai si la direction rapproche de la cible (score diminue).
     * @param dir la direction à tester
     * @param pos la position de départ
     * @return vrai si la direction est Good
     */
    public boolean isGoodDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] < grad.getScore()[pos.i()][pos.j()];
    }

    /**
     * Vrai si la direction ne change pas la distance à la cible (score égal).
     * @param dir la direction à tester
     * @param pos la position de départ
     * @return vrai si la direction est Acceptable
     */
    public boolean isAcceptableDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] == grad.getScore()[pos.i()][pos.j()];
    }

    /**
     * Vrai si la direction éloigne de la cible (score augmente).
     * @param dir la direction à tester
     * @param pos la position de départ
     * @return vrai si la direction est Impossible
     */
    public boolean isImpossibleDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] > grad.getScore()[pos.i()][pos.j()];
    }

}
