package org.openjfx.util;

import org.openjfx.model.Board;

/**
 * Fabrique de bots (IA) pour le jeu.
 * Permet de créer différents types de combattants selon la stratégie souhaitée.
 */
public class BotFactory{  

    /**
     * Crée un bot utilisant la stratégie fixe (ne bouge pas).
     * @param board le plateau de jeu
     * @return un combattant avec stratégie fixe
     */
    public static Fighter createFixedBot(Board board){
        return new Fighter(board, new FixedStrategy());
    }

    /**
     * Crée un bot utilisant la stratégie aléatoire.
     * @param board le plateau de jeu
     * @return un combattant avec stratégie aléatoire
     */
    public static Fighter createRandomBot(Board board){
        //board en parametre pour créer son propre gradient
        return new Fighter(board, new RandomStrategy(board));
    }
      
    /**
     * Crée un bot intelligent.
     * @param board le plateau de jeu
     * @return un combattant avec stratégie intelligente
     */
    public static Fighter createSmartBot(Board board){
        return new Fighter(board, new SmartStrategy(false));
    }

    /**
     * Crée un joueur contrôlable.
     * @param board le plateau de jeu
     * @return un combattant contrôlable par le joueur
     */
    public static Fighter createPlayerBot(Board board){
        return new Fighter(board, new SmartStrategy(true));
    }

    /**
     * Crée un combattant selon le type de stratégie demandé.
     * @param type le type de bot ("fixed", "random", "smart", etc.)
     * @param board le plateau de jeu
     * @return un combattant correspondant au type demandé
     */
    public static Fighter createFighter(String type, Board board){
        switch(type.toLowerCase()){
            case "fixed":
            case "fixe":
                // return createFixedBot(board);
            case "random":
            case "aléatoire":
            case "aleatoire":
                return createRandomBot(board);
            case "smart":
            case "intelligent":
            default:
                return createSmartBot(board);
        }
    }
}
