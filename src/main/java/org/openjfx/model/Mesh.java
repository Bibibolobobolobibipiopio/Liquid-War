package org.openjfx.model;

import java.util.*;

public class Mesh {
    private Board board;
    private List<Zone> zones;
        
    public Mesh(Board board) {
        this.board = board;
        this.zones = new ArrayList<>();
    }      
}