package org.openjfx.model;

/**
 * Enum représentant les directions possibles pour le mouvement des particules.
 */
public enum Direction {
    NORTH_NORTH_WEST(-1,2),
    NORTH_WEST(-1,1),
    WEST_NORTH_WEST(-2,1),
    WEST_SOUTH_WEST(-2,-1),
    SOUTH_WEST(-1,-1),
    SOUTH_SOUTH_WEST(-1,-2),
    SOUTH_SOUTH_EAST(1,-2),
    SOUTH_EAST(1,-1),
    EAST_SOUTH_EAST(2,-1),
    EAST_NORTH_EAST(2,1),
    NORTH_EAST(1,1),
    NORTH_NORTH_EAST(1,2);

    private final int x;
    private final int y;


    /**
     * Construit une direction avec les coordonnées x et y données.
     * @param x coordonnée x
     * @param y coordonnée y
     */
    Direction(int x, int y) {
        this.x = x;
        this.y = y;
    }


    /**
     * Récupère la coordonnée x pour cette direction.
     * @return coordonnée x
     */
    public int getX(){
        return x;
    }


    /**
     * Récupère la coordonnée y pour cette direction.
     * @return coordonnée y
     */
    public int getY(){
        return y;
    }
}
