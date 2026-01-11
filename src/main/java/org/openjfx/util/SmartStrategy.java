package org.openjfx.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openjfx.model.Board;
import org.openjfx.model.Direction;
import org.openjfx.model.InterestLevel;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;


/**
 * Stratégie de déplacement intelligente : le bot (ou joueur) choisit la meilleure direction selon le gradient et l'état du plateau.
 * Peut attaquer, se régénérer ou avancer selon la situation.
 */
public class SmartStrategy implements MovementStrategy{
    /** Permet d'évaluer les directions et leur intérêt. */
    private DirectionCalculator dirCalc;
    /** Vrai si cette stratégie est utilisée par un joueur humain. */
    private boolean isPlayer; // dissocier si c'est un joueur ou smart bot car ils utilisent le même algo

    /**
     * Construit une stratégie intelligente.
     * @param isPlayer vrai si c'est pour un joueur humain, faux pour un bot
     */
    public SmartStrategy(boolean isPlayer){
        this.dirCalc = new DirectionCalculator();
        this.isPlayer = isPlayer;
    }

    /**
     * Construit une stratégie intelligente pour un bot (isPlayer = false).
     */
    public SmartStrategy(){
        this(false);
    }

    /**
     * Met à jour la cible du bot intelligent : il vise le centre de gravité de l'équipe adverse la plus proche.
     * (Ne fait rien si c'est un joueur humain.)
     * @param board le plateau de jeu
     * @param gradient le gradient à mettre à jour
     * @param myColor la couleur du bot
     */
    @Override
    public void updateTarget(Board board, Gradient gradient, TeamColor myColor){
        if(isPlayer) return;
        //somme des coord x, y et nb toatal particule
        long[][] teamStats = new long[TeamColor.values().length][3];
        //parcours plateau pour trouver les partucules
        for(int x=0; x<board.getGridWidth(); x++){
            for(int y=0; y<board.getGridHeight(); y++){
                if(board.getParticleAt(x, y) != null){
                    TeamColor c = board.getColorAt(x, y);
                    int idx = c.ordinal();
                    teamStats[idx][0] += x;//somme x
                    teamStats[idx][1] += y;//somme y
                    teamStats[idx][2]++;//compteur
                }
            }
        }
        //CALCUL POUR TROUVER LA TEAM LA PLUS PROCHE
        int myIdx = myColor.ordinal();
        //calcul si on est toujours en vie
        if(teamStats[myIdx][2] > 0){
            //calcul centre gravité
            double myX = (double)teamStats[myIdx][0] / teamStats[myIdx][2];
            double myY = (double)teamStats[myIdx][1] / teamStats[myIdx][2];
            
            double minDist = Double.MAX_VALUE;
            int targetIdx = -1;
            
            //on compare avec toutes les autres equipes
            for(int i=0; i<teamStats.length; i++){
                if(i != myIdx && teamStats[i][2] > 0){
                    //centre de gravité de l'équipe cible
                    double eX = (double)teamStats[i][0] / teamStats[i][2];
                    double eY = (double)teamStats[i][1] / teamStats[i][2];
                    
                    //presque pythagore
                    double dist = Math.pow(myX - eX, 2) + Math.pow(myY - eY, 2);
                    
                    //l'équipe la plus prohce
                    if(dist < minDist){
                        minDist = dist;
                        targetIdx = i;
                    }
                }
            }
            
            //maj gradient
            if(targetIdx != -1){
                gradient.update((int)(teamStats[targetIdx][0] / teamStats[targetIdx][2]), (int)(teamStats[targetIdx][1] / teamStats[targetIdx][2]));
            }
        }
    }

    /**
     * Déplace le combattant selon la meilleure stratégie : avance, attaque ou régénère selon la situation.
     * @param board le plateau de jeu
     * @param x position x du combattant
     * @param y position y du combattant
     * @param grad le gradient à suivre
     */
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
    
    /**
     * Tente d'attaquer une particule ennemie dans la direction donnée.
     * @param board le plateau de jeu
     * @param attacker la particule qui attaque
     * @param x position x de l'attaquant
     * @param y position y de l'attaquant
     * @param dir direction de l'attaque
     * @param attackerColor couleur de l'attaquant
     * @return vrai si une attaque a eu lieu
     */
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
    
    /**
     * Tente de soigner une particule alliée dans la direction donnée.
     * @param board le plateau de jeu
     * @param healer la particule qui soigne
     * @param x position x du soigneur
     * @param y position y du soigneur
     * @param dir direction de la de la particule à soigner
     * @param healerColor couleur du soigneur
     * @return vrai si une guérison a eu lieu
     */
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
    
    /**
     * Trouve la première direction correspondant à un niveau d'intérêt donné.
     * @param interests map direction,niveau d'intérêt
     * @param level niveau d'intérêt recherché
     * @return la première direction trouvée ou null
     */
    private Direction findDirByInterest(Map<Direction,InterestLevel> interests, InterestLevel level){
        for(Direction dir : Direction.values()){
            if(interests.getOrDefault(dir, InterestLevel.IMPOSSIBLE) ==level){
                return dir;
            }
        }
        return null;
    }
    
    /**
     * Liste toutes les directions correspondant à un niveau d'intérêt donné.
     * @param interests map direction,niveau d'intérêt
     * @param level niveau d'intérêt recherché
     * @return liste des directions correspondantes
     */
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
