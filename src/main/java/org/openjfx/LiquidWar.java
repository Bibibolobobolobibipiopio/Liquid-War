package org.openjfx;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;
import org.openjfx.util.BotFactory;
import org.openjfx.util.Fighter;
import org.openjfx.util.Gradient;
import org.openjfx.view.BoardView;
import org.openjfx.view.MenuView;
import org.openjfx.view.ScorePanel;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class LiquidWar extends Application{
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage){
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Liquid War");
        primaryStage.setWidth(700);
        primaryStage.setHeight(650);

        showMenu();
        primaryStage.show();
    }

    private void showMenu(){
        MenuView menu = new MenuView();
        menu.getPlayButton().setOnAction(e ->startGame());
        menu.getQuitButton().setOnAction(e ->primaryStage.close());

        Scene menuScene = new Scene(menu, 700, 650);
        primaryStage.setScene(menuScene);
    }

    private void startGame(){
        try{
            Board test = new Board(60,60);

            for(int y = 2; y <= 6; y++){
                test.addWall(15, y);
                test.addWall(16, y);
                test.addWall(17, y);
            }

            for(int dx = -1; dx <= 1; dx++){
                test.addWall(11 + dx, 5);
                test.addWall(11 + dx, 6);
            }

            for(int x = 4; x <= 8; x++){
                test.addWall(x, 15);
                test.addWall(x, 16);
            }
            for(int i = 0; i < test.getGridWidth(); i++){
                test.addWall(i, 0);
                test.addWall(i, test.getGridHeight() - 1);
            }
            for(int x = 0; x < test.getGridWidth(); x++){
                for(int y = 0; y < test.getGridHeight(); y++){
                    test.setParticleAt(x, y, null);
                    if(x < 10 && y < 10){
                        test.setParticleAt(x, y, new Particle(TeamColor.RED, 100));
                    }
                    if(x < 15 && y > 45){
                        test.setParticleAt(x,y,new Particle(TeamColor.BLUE, 100));
                    }
                    if(x > 45 && y < 15){
                         test.setParticleAt(x, y, new Particle(TeamColor.YELLOW, 100));
                    }
                    if(x > 45 && y > 45){
                         test.setParticleAt(x, y, new Particle(TeamColor.GREEN, 100));
                    }
                }
            }

            BoardView board = new BoardView(test);
            // StackPane root = new StackPane();
            // root.getChildren().add(board);
            // root.setMinSize(600, 600);
            // root.setMaxSize(600, 600);

            BorderPane root = new BorderPane();

            ScorePanel scorePanel = new ScorePanel();
            scorePanel.update(test);

            root.setCenter(board);
            root.setRight(scorePanel);

            Scene gameScene = new Scene(root, 600, 600);
            primaryStage.setScene(gameScene);
            
            Gradient gradRed = new Gradient(test, TeamColor.RED);
            Gradient gradYellow = new Gradient(test, TeamColor.YELLOW);
            
            Fighter thuanh = BotFactory.createSmartBot(test);
            Fighter victor = BotFactory.createRandomBot(test);
            Fighter youcef = BotFactory.createFixedBot(test);
            Fighter luane = BotFactory.createSmartBot(test);

            board.setOnMouseMoved(new EventHandler<MouseEvent>(){
                @Override
                public void handle(MouseEvent event){ 
                    gradRed.update((int)event.getY()/10, (int)event.getX()/10);
                }
            });

            AnimationTimer gameLoop = new AnimationTimer(){
                private long lastUpdate = 0;

                @Override
                public void handle(long now){
        
                    //tab pour les stats des teams: somme coord x, somme coord y, nb total des particules de la team
                    long[][] teamStats = new long[TeamColor.values().length][3];

                    //parcours la grille pour trouver les particules
                    for(int x=0; x<test.getGridWidth(); x++){
                        for(int y=0; y<test.getGridHeight(); y++){
                            if(test.getParticleAt(x, y) != null){
                                TeamColor c = test.getColorAt(x, y);
                                int idx = c.ordinal(); //on recupere l'indice de la couluer
                                teamStats[idx][0] += x;
                                teamStats[idx][1] += y;
                                teamStats[idx][2]++;
                            }
                        }
                    }
                    int yellowIdx = TeamColor.YELLOW.ordinal();
                    
                    if(teamStats[yellowIdx][2] > 0){
                        double yX = (double)teamStats[yellowIdx][0] / teamStats[yellowIdx][2];
                        double yY = (double)teamStats[yellowIdx][1] / teamStats[yellowIdx][2];
                        
                        double minDist = Double.MAX_VALUE;
                        int targetIdx = -1; //indice de l'equipe cible
                        
                        //on compare avec toutes les autres equipes pour trouver la plus proche
                        for(int i=0; i<teamStats.length; i++){
                            if(i != yellowIdx && teamStats[i][2] > 0){
                                double eX = (double)teamStats[i][0] / teamStats[i][2];
                                double eY = (double)teamStats[i][1] / teamStats[i][2];
                                
                                double dist = Math.pow(yX - eX, 2) + Math.pow(yY - eY, 2);
                                
                                if(dist < minDist){
                                    minDist = dist;
                                    targetIdx = i;
                                }
                            }
                        }
                        
                        //on met a jour la cible du bot smart
                        if(targetIdx != -1){
                            gradYellow.update((int)(teamStats[targetIdx][0] / teamStats[targetIdx][2]), 
                                              (int)(teamStats[targetIdx][1] / teamStats[targetIdx][2]));
                        }
                    }

                    for(int i= 0; i<test.getGridHeight(); i++){
                        for(int j = 0;j < test.getGridWidth(); j++){
                            if(test.getParticleAt(i, j) != null){
                                TeamColor color = test.getColorAt(i, j);
                                    
                                if(color == TeamColor.RED){
                                    thuanh.moveFighter(i, j, gradRed);
                                }else if(color == TeamColor.BLUE){
                                    victor.moveFighter(i, j, null);
                                }else if(color == TeamColor.GREEN){
                                    youcef.moveFighter(i, j, null);
                                }else if(color == TeamColor.YELLOW){
                                    luane.moveFighter(i, j, gradYellow);
                                }
                            }
                        }
                    }
                    board.getChildren().clear();
                    board.update();
                    scorePanel.update(test);
                        
                    lastUpdate = now;
                }
            };
            gameLoop.start();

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
