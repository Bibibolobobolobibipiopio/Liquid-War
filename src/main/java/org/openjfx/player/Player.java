package org.openjfx.player;

import org.openjfx.model.TeamColor;
import org.openjfx.util.Gradient;
import org.openjfx.util.MovementStrategy;
import org.openjfx.view.BoardView;

import javafx.scene.Node;

public abstract class Player{

    protected double x;
    protected double y;
    private TeamColor color;
    private Gradient grad;
    protected MovementStrategy strategy;

    abstract void setListener(BoardView stage);

    public MovementStrategy getStrategy(){
        return this.strategy;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    TeamColor getTeamColor(){
        return this.color;
    }

    Gradient getGradient(){
        return this.grad;
    }

}
