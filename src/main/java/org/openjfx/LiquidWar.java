package org.openjfx;

import java.util.ArrayList;
import java.util.List;

import org.openjfx.model.Board;
import org.openjfx.model.Particle;
import org.openjfx.model.TeamColor;
import org.openjfx.player.GameController;
import org.openjfx.player.Player;
import org.openjfx.player.PlayerSelection;
import org.openjfx.util.BotFactory;
import org.openjfx.util.Fighter;
import org.openjfx.util.Gradient;
import org.openjfx.view.BoardView;
import org.openjfx.view.ConfigView;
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
    public final static double boardSize = 600;
    private ArrayList<GameController> controllers;
    private ArrayList<Player> players;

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
        menu.getPlayButton().setOnAction(e -> showConfig());
        menu.getQuitButton().setOnAction(e ->primaryStage.close());

        Scene menuScene = new Scene(menu, 700, 650);
        primaryStage.setScene(menuScene);
    }
    
    private void showConfig(){
        ConfigView config = new ConfigView();
        playerInit();
        config.getStartButton().setOnAction(e -> startGame(config.getBotTypes()));
        config.getBackButton().setOnAction(e -> showMenu());
        
        Scene configScene = new Scene(config, 700, 650);
        primaryStage.setScene(configScene);
    }

    private void playerInit(){
        this.controllers = new ArrayList<>();
        this.players = new ArrayList<>();
        Player p1 = PlayerSelection.getHumanPlayer();
        this.players.add(p1);
    }

    private void startGame(List<String> botTypes){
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
                    
                    //placement joueru (rouge) toujours là
                    if(x < 10 && y < 10){
                        test.setParticleAt(x, y, new Particle(TeamColor.RED, 100));
                    }
                    
                    //premier bot : bleu
                    if(botTypes.size() >= 1){
                        if(x < 15 && y > 45){
                            test.setParticleAt(x,y,new Particle(TeamColor.BLUE, 100));
                        }
                    }
                    
                    //bot 2 : vert
                    if(botTypes.size() >= 2){
                        if(x > 45 && y > 45){
                             test.setParticleAt(x, y, new Particle(TeamColor.GREEN, 100));
                        }
                    }
                    
                    //bot 3 : jaune
                    if(botTypes.size() >= 3){
                        if(x > 45 && y < 15){
                             test.setParticleAt(x, y, new Particle(TeamColor.YELLOW, 100));
                        }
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
            
            Gradient gradBlue = (botTypes.size() >= 1 && botTypes.get(0).equals("Intelligent")) ? new Gradient(test, TeamColor.BLUE) : null;
            Gradient gradGreen = (botTypes.size() >= 2 && botTypes.get(1).equals("Intelligent")) ? new Gradient(test, TeamColor.GREEN) : null;
            Gradient gradYellow = (botTypes.size() >= 3 && botTypes.get(2).equals("Intelligent")) ? new Gradient(test, TeamColor.YELLOW) : null;
            
            // Fighter thuanh = BotFactory.createPlayerBot(test);
            Fighter thuanh = new Fighter(test);
            
            Fighter victor = (botTypes.size() >= 1) ? BotFactory.createFighter(botTypes.get(0), test) : null;
            Fighter youcef = (botTypes.size() >= 2) ? BotFactory.createFighter(botTypes.get(1), test) : null;
            Fighter luane = (botTypes.size() >= 3) ? BotFactory.createFighter(botTypes.get(2), test) : null;

            // board.setOnMouseMoved(new EventHandler<MouseEvent>(){
            //     @Override
            //     public void handle(MouseEvent event){ 
            //         gradRed.update((int)event.getY()/10, (int)event.getX()/10);
            //     }
            // });
            GameController g = new GameController(board, players.get(0), TeamColor.RED, gradRed);

            AnimationTimer gameLoop = new AnimationTimer(){
                private long lastUpdate = 0;

                @Override
                public void handle(long now){
                    gradRed.update((int)(players.get(0).getY()/BoardView.pixelSize), (int)(players.get(0).getX()/BoardView.pixelSize));
                    if(victor != null) victor.updateTarget(gradBlue, TeamColor.BLUE);
                    if(luane != null) luane.updateTarget(gradYellow, TeamColor.YELLOW);
                    if(youcef != null) youcef.updateTarget(gradGreen, TeamColor.GREEN);

                    for(int i= 0; i<test.getGridHeight(); i++){
                        for(int j = 0;j < test.getGridWidth(); j++){
                            if(test.getParticleAt(i, j) != null){
                                TeamColor color = test.getColorAt(i, j);
                                    
                                if(color == TeamColor.RED){
                                    thuanh.moveFighter(i, j, gradRed);
                                }else if(color == TeamColor.BLUE){
                                    if(victor != null) victor.moveFighter(i, j, gradBlue);
                                }else if(color == TeamColor.GREEN){
                                    if(youcef != null) youcef.moveFighter(i, j, gradGreen);
                                }else if(color == TeamColor.YELLOW){
                                    if(luane != null) luane.moveFighter(i, j, gradYellow);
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
