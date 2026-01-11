package org.openjfx.util;
import java.util.EnumMap;
import java.util.Map;

import org.openjfx.model.Direction;
import org.openjfx.model.InterestLevel;


/**
 * Calcule les directions possibles et leur niveau d'intérêt à partir d'une position donnée sur un gradient.
 */
public class DirectionCalculator {

    /**
     * Évalue toutes les directions possibles depuis une position sur un gradient,
     * et attribue un niveau d'intérêt à chaque direction.
     * @param x la position x de départ
     * @param y la position y de départ
     * @param gradient la matrice des scores (plus bas = meilleur)
     * @return une map Direction,InterestLevel pour chaque direction
     */
    public Map<Direction, InterestLevel> eval(int x, int y, int[][] gradient){
        Map<Direction, InterestLevel> interests = new EnumMap<>(Direction.class);

        //on calcule la direction principale
        Direction mainDir = calculateMainDirection(x, y, gradient);
        int currentScore = gradient[x][y];
        
        //on évalue pour chaque direction
        for(Direction dir : Direction.values()){
            int newX = x+dir.getX();
            int newY = y+dir.getY();

            if(newX < 0 || newX >=gradient.length || newY <0 || newY >=gradient[0].length){
                interests.put(dir, InterestLevel.IMPOSSIBLE);
                continue;
            }
            
            int neighborScore = gradient[newX][newY];
            
            //on détermine le level of interest
            if(dir ==mainDir && neighborScore != Integer.MAX_VALUE){
                interests.put(dir, InterestLevel.MAIN);
            }else if(neighborScore <currentScore){
                interests.put(dir, InterestLevel.GOOD);
            }else if(neighborScore ==currentScore){
                interests.put(dir, InterestLevel.ACCEPTABLE);
            }else{
                interests.put(dir, InterestLevel.IMPOSSIBLE);
            }
        }
        return interests;
    }
    
    /**
     * Calcule la direction principale (meilleur score) à partir d'une position sur le gradient.
     * @param x la position x de départ
     * @param y la position y de départ
     * @param gradient la matrice des scores
     * @return la meilleure direction, ou null si aucune n'est accessible
     */
    private Direction calculateMainDirection(int x, int y, int[][] gradient){
        Direction bestDir = null;
        int bestScore = Integer.MAX_VALUE;
        
        for(Direction dir : Direction.values()){
            int newX = x+dir.getX();
            int newY = y+dir.getY();
            
            //si on est dans les limites de la grille
            if(newX >=0 && newX <gradient.length && newY >=0 && newY <gradient[0].length){
                int score =gradient[newX][newY];
                //onn update si le score est meilleur et si c'est accessible
                if(score <bestScore && score !=Integer.MAX_VALUE){
                    bestScore =score;
                    bestDir =dir;
                }
            }
        }
        return bestDir;
    }
}