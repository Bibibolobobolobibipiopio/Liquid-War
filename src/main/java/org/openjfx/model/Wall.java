package org.openjfx.model;

public class Wall { 
    private final int x;
    private final int y;
    
    public Wall(int x, int y){
        this.x = x;
        this.y = y;
    }
    
    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }

    @Override
    public boolean equals(Object o){
        return (o instanceof Wall w) && x == w.x && y == w.y;
    }

    @Override
    public int hashCode(){
        return 31 * x + y;
    }
}