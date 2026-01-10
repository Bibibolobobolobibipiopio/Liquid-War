package org.openjfx.player;

public class PlayerSelection{

    private static final HumanFactory humanFactory = new HumanFactory();
    private static final BotFactory botFactory = new BotFactory();

    public static Player getHumanPlayer(){
        return humanFactory.createPlayer();
    }

    public static Player getLocalPlayer(){
        return humanFactory.createLocalPlayer();
    }

    public static Player getBotPlayer(){
        return botFactory.createPlayer();
    }

}
