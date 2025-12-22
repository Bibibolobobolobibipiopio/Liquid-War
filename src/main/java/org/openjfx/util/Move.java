package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.Direction;
import org.openjfx.model.Position;

public class Move {

    private Gradient grad;
    private Board board;

    public Move(Gradient grad){
        this.grad = grad;
        this.board = grad.getBoard();
    }

    //ces fonctions demandent d'avoir check avant si pos + dir isInBounds
    public boolean isMainDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] == 0;
    }

    public boolean isGoodDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] < grad.getScore()[pos.i()][pos.j()];
    }

    public boolean isAcceptableDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] == grad.getScore()[pos.i()][pos.j()];
    }

    public boolean isImpossibleDirection(Direction dir, Position pos){
        return grad.getScore()[pos.i() + dir.getX()][pos.j() + dir.getY()] > grad.getScore()[pos.i()][pos.j()];
    }


}
