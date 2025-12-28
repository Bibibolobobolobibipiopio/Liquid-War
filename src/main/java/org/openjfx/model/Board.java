package org.openjfx.model;

import java.util.HashSet;
import java.util.Set;

public class Board {
    private Particle[][] tab;
    private int width;
    private int height;
    private Set<Wall> walls;

    public Board(int width, int height){
        System.out.println("constructeru board");
        this.width = width;
        this.height = height;
        this.tab =new Particle[width][height];
        this.walls = new HashSet<>();
    }

    public Board(Particle[][] tab){
        this.tab = tab;
        this.walls = new HashSet<>();
    }

    public boolean isInBounds(int x, int y){
        return x >= 0 && x < getGridWidth()
            && y >= 0 && y < getGridHeight();
    }

    public boolean isAvailable(int x, int y){
        return isInBounds(x, y)&& !isWall(x, y) && this.getParticleAt(x, y) == null;
    }

    public TeamColor getColorAt(int x, int y){
        if(tab[x][y] == null) return null;
        return tab[x][y].getColor();
    }

    public Particle getParticleAt(int x, int y){
        if(x >=0 && x < getGridWidth() && y >=0 && y <getGridHeight()){
            return tab[x][y];
        }
        return null;
    }

    public int getGridWidth(){
        return tab.length;
    }
    
    public int getGridHeight(){
    if(tab != null && tab.length > 0){
        return tab[0].length;
    }else{
        return 0;
    }
}
    
    public void setParticleAt(int x, int y, Particle particle){
        if(x >= 0 && x < getGridWidth() && y >= 0 && y < getGridHeight() && !isWall(x, y)){
            tab[x][y] = particle;
        }
    }
    
    public Particle[][] getGrid() {
        return tab;
    }

    public boolean addWall(int x, int y){
        if(isInBounds(x, y)){
            walls.add(new Wall(x, y));
            tab[x][y] = null;
            return true;
        }
        return false;
    }

    public boolean isWall(int x, int y){
        return walls.contains(new Wall(x, y));
    }

    public Set<Wall> getWalls(){
        return new HashSet<>(walls);
    }
}
