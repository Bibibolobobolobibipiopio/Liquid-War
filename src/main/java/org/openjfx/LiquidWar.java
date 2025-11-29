package org.openjfx;

import java.util.Random;

import org.openjfx.model.Color;
import org.openjfx.model.Particle;
import org.openjfx.util.ZoneCalculator;
import org.openjfx.view.Board;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class LiquidWar extends Application{
    @Override
    public void start(Stage primaryStage){
        // Label label = new Label("coucou Thu Anh");
        
        Particle[][] test = new Particle[400][400];
        for(int x = 0; x < 400; x++){
            for(int y = 0; y < 400; y++){
                Random r = new Random();
                int n = r.nextInt(4);
                if(n == 3){
                    test[x][y] = null;
                } else {
                    test[x][y] = new Particle(Color.values()[n]);
                }
            }
        }
        Board board = new Board(test);

        //teste DFS
        ZoneCalculator zoneCalc = new ZoneCalculator(board);
    
        int taille = zoneCalc.zoneSize(0, 0);
        System.out.println("taille : " + taille);

        StackPane root = new StackPane();
        root.getChildren().add(board);
        root.setMinSize(400, 400);
        board.setStyle("-fx-background-color: #ff007bff;");
        root.setStyle("-fx-background-color: #000000ff;");

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setTitle("Liquid War");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args){
        try {
            launch(args);
        } catch (Exception e) {
            System.out.println(e.getCause());
        }
    }
}
