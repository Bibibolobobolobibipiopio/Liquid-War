package org.openjfx;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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


/**
 * Classe principale de l'application Liquid War.
 * Gère le cycle de vie de l'application, l'affichage des vues (menu, configuration, jeu) et la boucle de jeu.
 */
public class LiquidWar extends Application{
    /** Fenêtre principale de l'application. */
    private Stage primaryStage;
    public final static double boardSize = 600;
    private ArrayList<GameController> controllers;
    private ArrayList<Player> players;
    private ArrayList<Fighter> fighters;

    /**
     * Point d'entrée JavaFX. Initialise la fenêtre et affiche le menu principal.
     * @param primaryStage la fenêtre principale fournie par JavaFX
     */
    @Override
    public void start(Stage primaryStage){
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Liquid War");
        primaryStage.setWidth(700);
        primaryStage.setHeight(650);

        showMenu();
        primaryStage.show();
    }

    /**
     * Affiche le menu principal avec les boutons "JOUER" et "QUITTER".
     */
    private void showMenu(){
        MenuView menu = new MenuView();
        menu.getPlayButton().setOnAction(e -> showConfig());
        menu.getQuitButton().setOnAction(e ->primaryStage.close());

        Scene menuScene = new Scene(menu, 700, 650);
        primaryStage.setScene(menuScene);
    }
    
    /**
     * Affiche la vue de configuration pour choisir le nombre et le type de bots.
     */
    private void showConfig(){
        ConfigView config = new ConfigView();
        config.getStartButton().setOnAction(e -> {
            playerInit(config.getNbPlayers());
            startGame(config.getBotTypes());
        });
        config.getBackButton().setOnAction(e -> showMenu());
        
        Scene configScene = new Scene(config, 700, 650);
        primaryStage.setScene(configScene);
    }

    private void playerInit(int nb){
        System.out.println("nbp: "+ nb);
        this.controllers = new ArrayList<>();
        this.players = new ArrayList<>();
        this.fighters = new ArrayList<>();
        Player p1 = PlayerSelection.makeHumanPlayer();
        this.players.add(p1);
        if(nb == 2){
            Player p2 = PlayerSelection.makeLocalPlayer();
            this.players.add(p2);
        }
    }

    /**
     * Démarre une partie avec la configuration choisie (types de bots).
     * Initialise le plateau, les bots, la vue et la boucle de jeu.
     * @param botTypes liste des types de bots sélectionnés
     */
    private void startGame(List<String> botTypes){
        try{
            Board test = new Board(60,60);

            //placement de murs et initialisation du plateau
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
                    
                    //placement joueur (rouge) toujours en haut à gauche
                    if(x < 10 && y < 10){
                        test.setParticleAt(x, y, new Particle(TeamColor.RED, 100));
                    }
                    
                    //bot 1 : bleu ou 2e joueur
                    if(botTypes.size() >= 1  || players.size() == 2){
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

            BorderPane root = new BorderPane();

            ScorePanel scorePanel = new ScorePanel();
            scorePanel.update(test);

            root.setCenter(board);
            root.setRight(scorePanel);

            Scene gameScene = new Scene(root, 600, 600);
            primaryStage.setScene(gameScene);
           
            // Gradient gradRed = new Gradient(test, TeamColor.RED);
            // Gradient gradBlue = new Gradient(test, TeamColor.BLUE);
            
            // Gradient gradBlue = (botTypes.size() >= 1 && botTypes.get(0).equals("Intelligent")) ? new Gradient(test, TeamColor.BLUE) : null;
            // Gradient gradGreen = (botTypes.size() >= 2 && botTypes.get(1).equals("Intelligent")) ? new Gradient(test, TeamColor.GREEN) : null;
            // Gradient gradYellow = (botTypes.size() >= 3 && botTypes.get(2).equals("Intelligent")) ? new Gradient(test, TeamColor.YELLOW) : null;
            
            // Fighter thuanh = BotFactory.createPlayerBot(test);
            Fighter thuanh = new Fighter(test);
            fighters.add(thuanh);
            if(players.size() == 1){
                Fighter victor = BotFactory.createFighter(botTypes.get(0), test);
                players.add(PlayerSelection.makeWithBotType(botTypes.get(0)));
                fighters.add(victor);
            } else {
                Fighter victor = new Fighter(test);
                fighters.add(victor);
            }
            if(botTypes.size() >= 2){
                Fighter youcef = BotFactory.createFighter(botTypes.get(1), test);
                players.add(PlayerSelection.makeWithBotType(botTypes.get(1)));
                fighters.add(youcef);
            }
            if(botTypes.size() >= 3){
                Fighter luane = BotFactory.createFighter(botTypes.get(2), test);
                players.add(PlayerSelection.makeWithBotType(botTypes.get(2)));
                fighters.add(luane);
            }
            

            for(int i = 0; i < players.size(); i++){
                GameController g = new GameController(board, players.get(i), TeamColor.values()[i], new Gradient(test, TeamColor.values()[i]));
                controllers.add(g);
            }

            //boucle principale du jeu
            AnimationTimer gameLoop = new AnimationTimer(){
                private long lastUpdate = 0;

                @Override
                public void handle(long now){

                    ArrayList<Thread> pseudoPool = new ArrayList<>();
                    for(GameController gc : controllers){
                        Thread t = Thread.startVirtualThread(gc);
                        pseudoPool.add(t);
                    }
                    try {
                        for(Thread tmp : pseudoPool){
                            tmp.join();
                        }
                    } catch (InterruptedException e){
                        e.printStackTrace();
                    }
                    // gradRed.update((int)(players.get(0).getY()/BoardView.pixelSize), (int)(players.get(0).getX()/BoardView.pixelSize));
                    // if(victor != null) victor.updateTarget(gradBlue, TeamColor.BLUE);
                    // if(luane != null) luane.updateTarget(gradYellow, TeamColor.YELLOW
                    for(int i = 0; i < fighters.size(); i++){
                        fighters.get(i).updateTarget(controllers.get(i).getGradient(), controllers.get(i).getColor());
                    }

                    //déplacement particules
                    for(int i= 0; i<test.getGridHeight(); i++){
                        for(int j = 0;j < test.getGridWidth(); j++){
                            if(test.getParticleAt(i, j) != null){
                                TeamColor color = test.getColorAt(i, j);
                                    
                                // if(color == TeamColor.RED){
                                //     thuanh.moveFighter(i, j, controllers.get(0).getGradient());
                                // }else if(color == TeamColor.BLUE){
                                //     victor.moveFighter(i, j, controllers.get(1).getGradient());
                                //     // if(victor != null) victor.moveFighter(i, j, gradBlue);
                                // }else if(color == TeamColor.GREEN){
                                //     if(youcef != null) youcef.moveFighter(i, j, gradGreen);
                                // }else if(color == TeamColor.YELLOW){
                                //     if(luane != null) luane.moveFighter(i, j, gradYellow);
                                // }
                                switch(color){
                                    case RED:
                                        fighters.get(0).moveFighter(i, j, controllers.get(0).getGradient());
                                        break;
                                    case BLUE:
                                        fighters.get(1).moveFighter(i, j, controllers.get(1).getGradient());
                                        break;
                                    case GREEN:
                                        fighters.get(2).moveFighter(i, j, controllers.get(2).getGradient());
                                        break;
                                    case YELLOW:
                                        fighters.get(3).moveFighter(i, j, controllers.get(3).getGradient());
                                        break;
                                    default:
                                        break;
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

    /**
     * Point d'entrée principal de l'application.
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args){
        try {
            launch(args);
        } catch (Exception e) {
            System.out.println(e.getCause());
        }
    }
}
