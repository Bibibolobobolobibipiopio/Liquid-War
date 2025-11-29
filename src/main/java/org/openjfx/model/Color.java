package org.openjfx.model;

public enum Color{

    RED("#FF0000"),
    GREEN("#00FF00"),
    BLUE("#0000FF");
    
    public String hex;

    Color(String hex){
        this.hex = hex;
    }

}
