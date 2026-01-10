package org.openjfx.player;

public class BotFactory implements PlayerFactory{

    @Override
    public Player createPlayer(){
        return new BotPlayer();
    }
    
}
