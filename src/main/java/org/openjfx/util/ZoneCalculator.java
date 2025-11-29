package org.openjfx.util;

import org.openjfx.model.Color;
import org.openjfx.model.Particle;
import org.openjfx.view.Board;

public class ZoneCalculator {
    private Board board;
    private boolean[][] visited;
    private int currentSize;

    public ZoneCalculator(Board board){
        this.board = board;
        this.visited= new boolean[(int)board.getWidth()][(int)board.getHeight()];
    }

    
    //DFS pour parcourir la grille
    public int zoneSize(int x, int y){
        resetVisits();
        currentSize = 0;
        
        Color teamColor = getColorAt(x,y); //on récupère la couleur de l'équipe pour laquelle ob veut calculer la taille
        if(teamColor == null){
            return 0;
        }
        
        //appel récursif
        explore(x, y, teamColor);
        
        return currentSize;
    }
    
    private void explore(int x, int y, Color teamColor) {
        System.out.println("explorer");
        visited[x][y] = true; //case actuelle
        currentSize++;
        
        //haut,bas,gauche,droite
        int[] dx = {-1,1,0,0};
        int[] dy = {0,0,-1,1};
        
        //on regarde les 4 cases adjacentes
        for(int i=0;i<4;i++){
            int newX = x+dx[i];
            int newY = y+dy[i];
            
            //si le voisin est dans les limites du plateau, qu'il n'a jamais été visité et qu'il est de la même couleur
            if (isValidPosition(newX, newY) && 
                !visited[newX][newY] && 
                isSameColor(newX, newY, teamColor)) {
                
                explore(newX, newY, teamColor);
            }
        }
    }

    private boolean isValidPosition(int x, int y){ //sommes-nous dans les limites du plateau
        return x >=0 && y >=0 && x <board.getWidth() && y <board.getHeight();
    }
    
    private boolean isSameColor(int x, int y, Color teamColor){ //compare la couleur de la case sur laquelle on se trouve à celle en paramètre
        Color color = getColorAt(x, y);
        return color !=null && color ==teamColor;
    }
    
    private Color getColorAt(int x, int y){
        Particle particle = board.getParticleAt(x, y);
        System.out.println("particule : " + particle);
        System.out.println("couleur de la particule : " + particle.color);
        return particle != null ? particle.color : null;
    }
    
    private void resetVisits(){
        for(int x = 0; x <board.getWidth(); x++){
            for(int y = 0; y <board.getHeight(); y++){
                visited[x][y] = false;
            }
        }
    }
}
