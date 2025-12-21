package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.Color;
import org.openjfx.model.Particle;

public class ZoneCalculator {
    private Board board;
    private boolean[][] visited;
    private int currentSize;

    public ZoneCalculator(Board board){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
        System.out.println("zonecalcutaor");
    }

    
    //DFS pour parcourir la grille
    public int zoneSize(int x, int y){
        System.out.println("zonesize");
        try{
            resetVisits();
            currentSize = 0;
            
            Color teamColor = getColorAt(x,y); //on récupère la couleur de l'équipe pour laquelle ob veut calculer la taille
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
    
    private void explore(int x, int y, Color teamColor) {
        System.out.println("explore");
        visited[x][y] = true; //case actuelle
        currentSize++;
        System.out.println("taille actuelle : " + currentSize);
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
    
    private boolean isSameColor(int x, int y, Color teamColor){ //compare la couleur de la case sur laquelle on se trouve à celle en paramètre
        Color color = getColorAt(x, y);
        return color !=null && color ==teamColor;
    }
    
    private Color getColorAt(int x, int y){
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

    public boolean areInSameZone(int x1, int y1, int x2, int y2){
        Color c1 = getColorAt(x1, y1);
        Color c2 = getColorAt(x2, y2);

        if(c1==null || c2 == null || c1 != c2){ //si pas de la meme couleur ou case vide
            return false;
        }

        zoneSize(x1, y1); //explore a partir de x1 y1
        return visited[x2][y2]; //verifie si on a croisé x2 y2
    }
}
