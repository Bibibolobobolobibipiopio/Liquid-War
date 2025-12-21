package org.openjfx.util;

import java.util.ArrayList;

import org.openjfx.model.Board;
import org.openjfx.model.Color;
import org.openjfx.model.Position;

public class Gradient{
    
    private Board board;
    private boolean[][] visited;
    private int[][] score;
    private Color color;
    private int cursorX;    //on admet pour l'instant que le curseur pointe sur un seul pixel
    private int cursorY;    //on verra si on fait des cibles plus grandes

    public Gradient(Board board, Color color){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
        this.color = color;
        this.cursorX = board.getGridWidth()/2;
        this.cursorY = board.getGridHeight()/2;
    }

    public Gradient(Board board, Color color, int x, int y){
        this.board = board;
        this.visited= new boolean[board.getGridWidth()][board.getGridHeight()];
        this.color = color;
        this.cursorX = x;
        this.cursorY = y;
    }

    private void getGradient(){
        reset();
        // updateNeighbors(0, cursorX, cursorY);
        score[cursorX][cursorY] = 0;
        visited[cursorX][cursorY] = true;

        //faudrait voir quel ordre faire par convention
        int dX[] = {-1, 0, 1, 0};
        int dY[] = {0, 1, 0, -1};
     
        ArrayList<Position> list = new ArrayList<>();
        //bfs
        list.add(new Position(cursorX, cursorY));

        int currentScore = 0;
        while(!list.isEmpty()){
            
            Position tmp = list.removeFirst();

            for(int i = 0; i < 4; i++){
                int newX = tmp.i() + dX[i];
                int newY = tmp.j() + dY[i];

                if(board.isInBounds(newX, newY)){
                    list.add(new Position(newX, newY));
                    visited[newX][newY] = true;
                    if(board.getColorAt(newX, newY) != null && board.getColorAt(newX, newY) == this.color){
                        score[newX][newY] = currentScore + 1;
                    }
                }
            }
            currentScore++;
        }
        
    }

    //une version itérative serait probablement meilleure pour la perf
    private void updateNeighbors(int value, int x, int y){
        if(!visited[x][y] || (value < score[x][y] && score[x][y] != Integer.MAX_VALUE)){
            score[x][y] = value;    
            visited[x][y] = true;
        } 
        
    }

    //ça ira plus vite de faire les deux en même temps
    private void reset(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                score[i][j] = Integer.MAX_VALUE;
                visited[i][j] = false;
            }
        }
    }

    private void resetVisited(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                visited[i][j] = false;
            }
        }
    }

    private void resetScore(){
        for(int i = 0; i < board.getGridWidth(); i++){
            for(int j = 0; j < board.getGridHeight(); j++){
                score[i][j] = Integer.MAX_VALUE;
            }
        }
    }

    public static void print_test(){

    }

    // public static void main(String[] args) {
        
    //     print_test();
    // }




}
