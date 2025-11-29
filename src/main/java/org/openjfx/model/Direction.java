package org.openjfx.model;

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

    private final double x;
    private final double y;

    Direction(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }
}
