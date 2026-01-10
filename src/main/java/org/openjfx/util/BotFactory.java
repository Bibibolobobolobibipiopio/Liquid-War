package org.openjfx.util;

import org.openjfx.model.Board;

public class BotFactory{  
    public static Fighter createFixedBot(Board board){
        return new Fighter(board, new FixedStrategy());
    }

    public static Fighter createRandomBot(Board board){
        //board en parametre pour créer son propre gradient
        return new Fighter(board, new RandomStrategy(board));
    }
      
    public static Fighter createSmartBot(Board board){
        return new Fighter(board, new SmartStrategy());
    }

    public static Fighter createFighter(String type, Board board){
        switch(type.toLowerCase()){
            case "fixed":
                return createFixedBot(board);
            case "random":
                return createRandomBot(board);
            case "smart":
            default:
                return createSmartBot(board);
        }
    }
}
