package org.openjfx;

import java.util.Random;

import org.openjfx.model.Board;
import org.openjfx.model.Color;
import org.openjfx.model.Particle;
import org.openjfx.util.ZoneCalculator;
import org.openjfx.view.BoardView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class LiquidWar extends Application{
    @Override
    public void start(Stage primaryStage){
        // Label label = new Label("coucou Thu Anh");
        System.out.println("start");
        try{
            Board test = new Board(400,400);
            System.out.println("board");
            for(int x = 0; x < test.getGridWidth(); x++){
                for(int y = 0; y < test.getGridHeight(); y++){
                    Random r = new Random();
                    int n = r.nextInt(4);
                    if(n == 3){
                        test.setParticleAt(x, y, null);
                    } else {
                        test.setParticleAt(x,y,new Particle(Color.values()[n]));
                    }
                }
            }
            BoardView board = new BoardView(test);
            System.out.println("board view");

            StackPane root = new StackPane();
            root.getChildren().add(board);
            root.setMinSize(400, 400);
            board.setStyle("-fx-background-color: #ff007bff;");
            root.setStyle("-fx-background-color: #000000ff;");

            Scene scene = new Scene(root, 400, 400);
            primaryStage.setTitle("Liquid War");
            primaryStage.setScene(scene);
            primaryStage.show();
                        System.out.println("scene");


            //teste DFS
            ZoneCalculator zoneCalc = new ZoneCalculator(test);
            System.out.println("zone calcS");
        
            int taille = zoneCalc.zoneSize(0, 0);
            System.out.println("taille : " + taille);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        try {
            launch(args);
        } catch (Exception e) {
            System.out.println(e.getCause());
        }
    }
}
