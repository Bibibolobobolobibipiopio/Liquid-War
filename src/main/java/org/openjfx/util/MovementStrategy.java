package org.openjfx.util;

import org.openjfx.model.Board;
import org.openjfx.model.TeamColor;

public interface MovementStrategy{
    void move(Board board, int x, int y, Gradient gradient);
    default void updateTarget(Board board, Gradient gradient, TeamColor myColor){}
}