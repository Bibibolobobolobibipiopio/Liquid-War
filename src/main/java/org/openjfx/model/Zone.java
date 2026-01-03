package org.openjfx.model;

import org.openjfx.model.TeamColor;
import java.util.EnumMap;
import java.util.Map;

public class Zone {
    private int x;
    private int y;
    private int size;
    private TeamColor color;
    private boolean isWall;
    
    //les zones en contact
    private Map<Direction,Zone> adjacentZones;
    
    public Zone(int id, int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.isWall = false;
        this.adjacentZones = new EnumMap<>(Direction.class);
    }
    
    public int getX(){ 
        return this.x; 
    }

    public int getY(){ 
        return this.y;
    }

    public int getSize(){ 
        return this.size;
    }

    public TeamColor getColor(){
        return this.color;
    }

    public void setColor(TeamColor newColor){ 
        this.color = newColor;
    }

    public boolean isWall(){
        return isWall;
    }
    
    public void addAdjacentZones(Direction dir, Zone zone){
        adjacentZones.put(dir, zone);
    }
    
    public Map<Direction, Zone> getAdjacentZones(){
        return new EnumMap<>(adjacentZones);
    }
    
    public boolean contains(int px, int py){
        return px >=x && px <x+size && py >=y && py <y+size;
    }
}