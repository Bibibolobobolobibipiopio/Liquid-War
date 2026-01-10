package org.openjfx.player;

import org.openjfx.LiquidWar;
import org.openjfx.model.TeamColor;
import org.openjfx.view.BoardView;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.input.MouseEvent;

public class HumanPlayer extends Player{

    final boolean mainPlayer;

    HumanPlayer(boolean b){
        this.x = 50;
        this.y = 0;
        this.mainPlayer = b;
    }

    @Override
    void moveCursor() {

    }

    @Override
    TeamColor getTeamColor() {
        return TeamColor.RED;
    }

    @Override
    void setListener(BoardView stage){
        // System.out.println("dans setlistener");
        if(mainPlayer){
            stage.setOnMouseMoved(new EventHandler<MouseEvent>(){
                @Override
                public void handle(MouseEvent event){
                    // System.out.println("x: " + event.getX() + " y: " + event.getY());
                    x = event.getX();
                    y = event.getY();
                }
            });
        } else {
            stage.requestFocus();
            stage.setOnKeyPressed(e -> {
                switch (e.getCode()) {
                    case Z:
                        System.out.println("dans z");
                        if(y >= 10) y -= 10;
                        break;
                    case Q:
                        System.out.println("dans Q");
                        if(x >= 10) x -= 10;
                        break;
                    case S:
                        System.out.println("dans S");
                        if(y < LiquidWar.boardSize) y += 10;
                        break;
                    case D:
                        System.out.println("dans D");
                        if(x < LiquidWar.boardSize) x += 10;
                        break;
                    default:
                        break;
                }
            });

        }
    }

}
