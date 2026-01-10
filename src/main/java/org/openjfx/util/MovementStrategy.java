package org.openjfx.util;

import org.openjfx.model.Board;

public interface MovementStrategy{
    void move(Board board, int x, int y, Gradient gradient);
}
