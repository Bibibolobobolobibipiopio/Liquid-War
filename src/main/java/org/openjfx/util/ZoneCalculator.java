package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;


/**
 * Permet de calculer la taille d'une zone (région connectée de même couleur) sur le plateau.
 * Utilise un parcours en profondeur (DFS) pour explorer les zones.
 */
public class ZoneCalculator {
    /** Le plateau de jeu associé. */
    private Board board;
    /** Matrice des cases déjà visitées lors de l'exploration. */
    private boolean[][] visited;
    /** Taille courante de la zone explorée. */
    private int currentSize;

    /**
     * Construit un calculateur de zones pour un plateau donné.
     * @param board le plateau de jeu
     */
    public ZoneCalculator(Board board){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
    }

    
    //DFS pour parcourir la grille
    /**
     * Calcule la taille de la zone connectée de même couleur à partir de (x, y).
     * @param x position x de départ
     * @param y position y de départ
     * @return la taille de la zone
     */
    public int zoneSize(int x, int y){
        try{
            resetVisits();
            currentSize = 0;
            
            TeamColor teamColor = getColorAt(x,y); //on récupère la couleur de l'équipe pour laquelle ob veut calculer la taille
            if(teamColor == null){
                return 0;
            }
            
            //appel récursif
            explore(x, y, teamColor);
            
            return currentSize;
        }catch(Exception e){
            e.printStackTrace();
            return 0;
        }
        
    }
    
    private void explore(int x, int y, TeamColor teamColor) {
        System.out.println("explore");
        visited[x][y] = true; //case actuelle
        currentSize++;
        //System.out.println("taille actuelle : " + currentSize);
        //haut,bas,gauche,droite
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        
        //on regarde les 4 cases adjacentes
        for(int i=0;i<4;i++){
            int newX = x+dx[i];
            int newY = y+dy[i];
            
            //si le voisin est dans les limites du plateau, qu'il n'a jamais été visité et qu'il est de la même couleur
            if(isValidPosition(newX, newY) && !visited[newX][newY] && isSameColor(newX, newY, teamColor)){ 
                explore(newX, newY, teamColor);
            }
        }
    }

    private boolean isValidPosition(int x, int y){ //sommes-nous dans les limites du plateau
        return x >=0 && y >=0 && x <board.getGridWidth() && y <board.getGridHeight();
    }
    
    private boolean isSameColor(int x, int y, TeamColor teamColor){ //compare la couleur de la case sur laquelle on se trouve à celle en paramètre
        TeamColor color = getColorAt(x, y);
        return color !=null && color ==teamColor;
    }
    
    private TeamColor getColorAt(int x, int y){
        Particle particle = board.getParticleAt(x, y);
        return particle!= null? particle.getColor() :null;
    }
    
    private void resetVisits(){
        for(int x = 0; x <board.getGridWidth(); x++){
            for(int y = 0; y <board.getGridHeight(); y++){
                visited[x][y] = false;
            }
        }
    }

    /**
     * Vérifie si deux positions sont dans la même zone connectée de même couleur.
     * @param x1 position x du premier point
     * @param y1 position y du premier point
     * @param x2 position x du second point
     * @param y2 position y du second point
     * @return vrai si les deux points sont dans la même zone, faux sinon
     */
    public boolean areInSameZone(int x1, int y1, int x2, int y2){
        TeamColor c1 = getColorAt(x1, y1);
        TeamColor c2 = getColorAt(x2, y2);

        if(c1==null || c2 == null || c1 != c2){ //si pas de la meme couleur ou case vide
            return false;
        }

        zoneSize(x1, y1); //explore a partir de x1 y1
        return visited[x2][y2]; //verifie si on a croisé x2 y2
    }
}
