package org.openjfx.player;

import org.openjfx.model.TeamColor;
import org.openjfx.util.Gradient;
import org.openjfx.view.BoardView;

import javafx.scene.Node;

public abstract class Player{

    double x;
    double y;
    private TeamColor color;
    private Gradient grad;

    void moveCursor(){
         
    }

    void updateGradient(){
        this.grad.update((int)y/10, (int)x/10);
    }

    abstract void setListener(BoardView stage);

    void setTeamColor(TeamColor color){
        this.color = color;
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
