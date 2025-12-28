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
        // if(energy == 100) return "-fx-background-color: " + hex + ";";
        Color c = Color.decode(hex);
        // System.out.println("red init = " + c.getRed());
        // System.out.println("green init= " + c.getGreen());
        // System.out.println("blue init= " + c.getBlue());
        float percentage = (float)energy / 100;
        // System.out.println("percentage = " + percentage);
        int red = (int)(c.getRed() * percentage);
        int green = (int)(c.getGreen() * percentage);
        int blue = (int)(c.getBlue() * percentage);
        // System.out.println("red = " + red);
        // System.out.println("green = " + green);
        // System.out.println("blue = " + blue);
        // System.out.println("energy = " + energy);
        return "-fx-background-color: rgb(" + red + "," + green + "," + blue + ");";

        // float[] hsbvalues = new float[3];
        // // Color.RGBtoHSB(red, green, blue, hsbvalues);
        // Color.RGBtoHSB(c.getRed(), c.getGreen(), c.getBlue(), hsbvalues);
        // Color res = Color.getHSBColor(hsbvalues[0], hsbvalues[1] * percentage, hsbvalues[2]);
        // return "-fx-background-color: rgb(" + res.getRed() + "," + res.getGreen() + "," + res.getBlue() + ");";
    }

}
