package org.openjfx.model;

import java.awt.Color;

public enum TeamColor{

    RED("#FF0000"),
    GREEN("#00FF00"),
    BLUE("#0000FF");
    
    public final String hex;

    TeamColor(String hex){
        this.hex = hex;
    }

    public static String renderedColor(String hex, int energy){
        Color c = Color.decode(hex);
        int red = c.getRed() * (energy / 100);
        int green = c.getGreen() * (energy / 100);
        int blue = c.getBlue() * (energy / 100);
        return "-fx-background-color: rgb(" + red + "," + green + "," + blue + ";";
    }

}
