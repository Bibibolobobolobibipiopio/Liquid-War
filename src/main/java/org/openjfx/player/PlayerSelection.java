package org.openjfx.player;

public class PlayerSelection{

    private static final HumanFactory humanFactory = new HumanFactory();
    private static final BotFactory botFactory = new BotFactory();

    public static Player makeHumanPlayer(){
        return humanFactory.createPlayer();
    }

    public static Player makeLocalPlayer(){
        return humanFactory.createLocalPlayer();
    }

    public static Player makeBotPlayer(){
        return botFactory.createPlayer();
    }

    public static Player makeSmartBotPlayer(){
        return botFactory.createSmartBotPlayer();
    }

    public static Player makeFixedBotPlayer(){
        return botFactory.createFixedBotPlayer();
    }

    public static Player makeRandomBotPlayer(){
        return botFactory.createRandomBotPlayer();
    }

    public static Player makeWithBotType(String type){
        switch(type.toLowerCase()){
            case "fixed":
            case "fixe":
                return makeFixedBotPlayer();
            case "random":
            case "aléatoire":
            case "aleatoire":
                return makeRandomBotPlayer();
            case "smart":
            case "intelligent":
            default:
                return makeSmartBotPlayer();
        }
    }

}
