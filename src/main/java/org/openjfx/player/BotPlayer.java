package org.openjfx.player;

import org.openjfx.model.TeamColor;
import org.openjfx.util.MovementStrategy;
import org.openjfx.view.BoardView;

import javafx.scene.Node;

public class BotPlayer extends Player{

    BotPlayer(MovementStrategy strat){
        this.strategy = strat;
    }

    @Override
    void setListener(BoardView stage){
        //n'en a pas besoin
    }
    
}
