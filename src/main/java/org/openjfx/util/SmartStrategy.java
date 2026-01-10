package org.openjfx.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openjfx.model.Board;
import org.openjfx.model.Direction;
import org.openjfx.model.InterestLevel;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;

public class SmartStrategy implements MovementStrategy{
    private DirectionCalculator dirCalc;
    
    public SmartStrategy(){
        this.dirCalc = new DirectionCalculator();
    }

    @Override
    public void move(Board board, int x, int y, Gradient grad){
        if(!board.isInBounds(x, y)){
            return;
        }

        Particle fighter = board.getParticleAt(x, y);
        if(fighter ==null){
            return;
        }

        TeamColor fighterTeam = fighter.getColor();
        int[][] gradScore = grad.getScore();
        
        //on recup toutes les directions possibles
        Map<Direction, InterestLevel> interests = dirCalc.eval(x, y, gradScore);
        
        //si a main direction est libre et qu'il y a personne dessus, on y va
        Direction mainDir = findDirByInterest(interests, InterestLevel.MAIN);
        if(mainDir != null && canMoveEmpty(board, fighter, x, y, mainDir)){
            return;
        }
        
        //il y a une direction GOOD avec personne dessus, on y va
        List<Direction> goodDirs = findAllDirByInterest(interests, InterestLevel.GOOD);
        for(Direction goodDir : goodDirs){
            if(canMoveEmpty(board, fighter, x, y, goodDir)){
                return;
            }
        }
        
        //direction acceptable avec personne dessus, on y va
        List<Direction> acceptableDirs = findAllDirByInterest(interests, InterestLevel.ACCEPTABLE);
        for(Direction accDir : acceptableDirs){
            if(canMoveEmpty(board, fighter, x, y, accDir)){
                return;
            }
        }
        
        //main direction mais y a un adversaire dessus, on attaque
        if(mainDir != null && canAttack(board, fighter, x, y, mainDir, fighterTeam)){
            return;
        }
        
        //direction godd mais y a un adversaire dessus, on attaque
        for(Direction goodDir : goodDirs){
            if(canAttack(board, fighter, x, y, goodDir, fighterTeam)){
                return;
            }
        }
        
        //main direction avec un coéquipier dessus, on regen
        if(mainDir != null && canHeal(board, fighter, x, y, mainDir, fighterTeam)){
            return;
        }
    }

    //se deplacer sur une case vide
    private boolean canMoveEmpty(Board board, Particle fighter, int x, int y, Direction dir){
        int newX = x+dir.getX();
        int newY = y+dir.getY();
        
        if(board.isInBounds(newX, newY) &&board.isAvailable(newX, newY)){
            board.setParticleAt(newX, newY, fighter);
            board.setParticleAt(x, y, null);
            return true;
        }
        return false;
    }
    
    //attaque l'adversaire
    private boolean canAttack(Board board, Particle attacker, int x, int y, Direction dir, TeamColor attackerColor){
        int newX = x + dir.getX();
        int newY = y + dir.getY();
        
        if(board.isInBounds(newX, newY) && !board.isWall(newX, newY)){
            Particle target = board.getParticleAt(newX, newY);
            if(target !=null && target.getColor() !=attackerColor){
                attacker.attack(target);
                //on change de position si la cible s'est fait tuée
                if(target.getColor() == attackerColor) {
                    board.setParticleAt(newX, newY, attacker);
                    board.setParticleAt(x, y, target);
                }
                return true;
            }
        }
        return false;
    }
    
    private boolean canHeal(Board board, Particle healer,int x,int y,Direction dir, TeamColor healerColor){
        int newX = x+dir.getX();
        int newY = y+dir.getY();
        
        if(board.isInBounds(newX,newY) && !board.isWall(newX, newY)){
            Particle mate = board.getParticleAt(newX, newY);
            if(mate != null && mate.getColor() ==healerColor){
                healer.regen(mate);
                return true;
            }
        }
        return false;
    }
    
    //pour trouver la premiere direction associée au level of interest
    private Direction findDirByInterest(Map<Direction,InterestLevel> interests, InterestLevel level){
        for(Direction dir : Direction.values()){
            if(interests.getOrDefault(dir, InterestLevel.IMPOSSIBLE) ==level){
                return dir;
            }
        }
        return null;
    }
    
    //liste toutes les directions asoociées au level of interest
    private List<Direction> findAllDirByInterest(Map<Direction,InterestLevel> interests, InterestLevel level){
        List<Direction> directions = new ArrayList<>();
        for(Direction dir : Direction.values()){
            if(interests.getOrDefault(dir,InterestLevel.IMPOSSIBLE) ==level){
                directions.add(dir);
            }
        }
        return directions;
    }
}
