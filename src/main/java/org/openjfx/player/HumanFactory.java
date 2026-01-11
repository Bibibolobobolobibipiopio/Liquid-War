package org.openjfx.player;

//nom de classe à revoir 
public class HumanFactory implements PlayerFactory{

    @Override
    public Player createPlayer(){
        return new HumanPlayer(true);
    }

    public Player createLocalPlayer(){
        return new HumanPlayer(false);
    }
    
}
