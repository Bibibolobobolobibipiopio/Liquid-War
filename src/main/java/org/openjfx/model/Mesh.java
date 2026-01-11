package org.openjfx.model;

import java.util.*;

/**
 * Represents a mesh structure for the board, containing a list of zones.
 */
public class Mesh {
    /**
     * The board associated with this mesh.
     */
    private Board board;
    /**
     * The list of zones in the mesh.
     */
    private List<Zone> zones;

    /**
     * Constructs a Mesh for the given board.
     * @param board the board to associate with this mesh
     */
    public Mesh(Board board) {
        this.board = board;
        this.zones = new ArrayList<>();
    }
}