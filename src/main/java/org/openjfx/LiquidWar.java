package org.openjfx;

import java.util.Random;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;
import org.openjfx.util.Fighter;
import org.openjfx.util.Gradient;
import org.openjfx.util.ZoneCalculator;
import org.openjfx.view.BoardView;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class LiquidWar extends Application{

    @Override
    public void start(Stage primaryStage){
        // Label label = new Label("coucou Thu Anh");
        try{
            Board test = new Board(60,60);
            test.addWall(16, 2);
            test.addWall(16, 3);
            test.addWall(16, 4);
            test.addWall(16, 5);
            test.addWall(16, 6);

            //test.addWall(8, 2);
            //test.addWall(8, 3);
            //test.addWall(8, 4);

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
            System.out.println("board");
            Random rand = new Random();
            for(int x = 0; x < test.getGridWidth(); x++){
                for(int y = 0; y < test.getGridHeight(); y++){
                    //Random r = new Random();
                    //int n = r.nextInt(4);
                    //if(n == 3){
                        test.setParticleAt(x, y, null);
                    //} else {
                        //Random r2 = new Random();
                        //int n2 = r2.nextInt(30,101);
                        // test.setParticleAt(x,y,new Particle(TeamColor.values()[n], n2));
                        //test.setParticleAt(x,y,new Particle(TeamColor.RED, n2));
                        // test.setParticleAt(x,y,new Particle(TeamColor.values()[n]));
                    
                        if(x < 10 && y < 10){
                            test.setParticleAt(x, y, new Particle(TeamColor.RED, 100));
                        }

                        if(x > 20 && x < 40 && y > 20 && y < 40){
                            test.setParticleAt(x,y,new Particle(TeamColor.BLUE, 100));
                        }
                }
            }
            BoardView board = new BoardView(test);

            StackPane root = new StackPane();
            root.getChildren().add(board);
            root.setMinSize(600, 600);
            root.setMaxSize(600, 600);
            //board.setStyle("-fx-background-color: #ff007bff;");
            //root.setStyle("-fx-background-color: #000000ff;");

            Scene scene = new Scene(root, 600, 600);
            primaryStage.setTitle("Liquid War");
            primaryStage.setScene(scene);
            primaryStage.show();

            //teste DFS
            ZoneCalculator zoneCalc = new ZoneCalculator(test);
            Gradient gradRed = new Gradient(test, TeamColor.RED);
            Fighter thuanh = new Fighter(test);

            // System.out.println("avant move:");
            // printBoard(test);
            // thuanh.moveFighter(1, 1, gradRed);
            // System.out.println("après move:");
            // printBoard(test);
            // Gradient gradGreen = new Gradient(test, Color.GREEN);
            // Gradient gradBlue = new Gradient(test, Color.BLUE);
        
            int taille = zoneCalc.zoneSize(0, 0);

            board.setOnMouseMoved(new EventHandler<MouseEvent>(){

                @Override
                public void handle(MouseEvent event){
                    // System.out.println("cursorY = " + (int)event.getY()/10 + " && cursorX = " + (int)event.getX()/10);
                    gradRed.update((int)event.getY()/10, (int)event.getX()/10);
                    root.getChildren().clear();
                    for(int i= 0; i<test.getGridHeight(); i++){
                        for(int j = 0;j < test.getGridWidth(); j++){
                            if(test.getParticleAt(i, j) != null){
                                if(test.getColorAt(i, j) == TeamColor.RED){
                                    thuanh.moveFighter(i, j, gradRed);
                                }
                            }
                        }
                    }
                    board.getChildren().clear();
                    board.update();
                    root.getChildren().add(board);
                }
            });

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
