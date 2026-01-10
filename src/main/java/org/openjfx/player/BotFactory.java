package org.openjfx.player;

import org.openjfx.util.FixedStrategy;
import org.openjfx.util.RandomStrategy;
import org.openjfx.util.SmartStrategy;

public class BotFactory implements PlayerFactory{

    @Override
    public Player createPlayer(){
        return new BotPlayer(new SmartStrategy(false));
    }

    public Player createSmartBotPlayer(){
        return new BotPlayer(new SmartStrategy(false));
    }

    public Player createFixedBotPlayer(){
        return new BotPlayer(new FixedStrategy());
    }

    public Player createRandomBotPlayer(){
        return new BotPlayer(new RandomStrategy());
    }
    
}
