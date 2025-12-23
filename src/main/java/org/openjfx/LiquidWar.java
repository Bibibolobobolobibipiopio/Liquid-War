package org.openjfx;

import java.util.Random;

import org.openjfx.model.Board;
import org.openjfx.model.Color;
import org.openjfx.model.Particle;
import org.openjfx.util.Fighter;
import org.openjfx.util.Gradient;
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
        try{
            Board test = new Board(20,20);

            test.addWall(16, 2);
            test.addWall(16, 3);
            test.addWall(16, 4);
            test.addWall(16, 5);
            test.addWall(16, 6);

            test.addWall(8, 2);
            test.addWall(8, 3);
            test.addWall(8, 4);

            test.addWall(11, 5);
            test.addWall(11, 6);

            test.addWall(4, 15);
            test.addWall(5, 15);
            test.addWall(6, 15);
            test.addWall(7, 15);
            test.addWall(8, 15);

            for(int i = 0; i < test.getGridWidth(); i++){
            test.addWall(i, 0);
            test.addWall(i, test.getGridHeight() - 1);
        }

        for(int x = 0; x < test.getGridWidth(); x++){
            for(int y = 0; y < test.getGridHeight(); y++){
                if(!test.isWall(x, y)){
                    Random r = new Random();
                    int n = r.nextInt(4);
                    if(n == 3){
                        test.setParticleAt(x, y, null);
                    } else {
                        test.setParticleAt(x, y, new Particle(Color.values()[n]));
                    }
                }
            }
        }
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

            StackPane root = new StackPane();
            root.getChildren().add(board);
            root.setMinSize(400, 400);
            root.setMaxSize(400, 400);
            board.setStyle("-fx-background-color: #ff007bff;");
            root.setStyle("-fx-background-color: #000000ff;");

            Scene scene = new Scene(root, 400, 400);
            primaryStage.setTitle("Liquid War");
            primaryStage.setScene(scene);
            primaryStage.show();

            //teste DFS
            ZoneCalculator zoneCalc = new ZoneCalculator(test);
            Gradient gradRed = new Gradient(test, Color.RED);
            Fighter thuanh = new Fighter(test);

            // Gradient gradGreen = new Gradient(test, Color.GREEN);
            // Gradient gradBlue = new Gradient(test, Color.BLUE);
        
            int taille = zoneCalc.zoneSize(0, 0);

            //System.out.println("---------------- RED TEAM GRADIENT ----------------");
            //gradRed.print_test();
            // System.out.println("---------------- GREEN TEAM GRADIENT ----------------");
            // gradBlue.print_test();
            // System.out.println("---------------- BLUE TEAM GRADIENT ----------------");
            // gradGreen.print_test();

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
