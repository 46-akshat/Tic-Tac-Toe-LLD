package org.example;

import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class Game {
private GameBoard gameBoard;
private Deque<Player> players;
private Player player;

public Game(GameBoard gameBoard,Deque<Player> players){
    this.gameBoard=gameBoard;
    this.players=players;
    this.player=players.peek();
}
private void switchplayer(){
    players.addLast(players.removeFirst());
    player=players.peek();

}
public void startgame(){
    Scanner sc=new Scanner(System.in);
    boolean gameover=false;
    while(!gameover){
        gameBoard.printboard();
        System.out.println(player.getName()+" 's turn .Enter row and column: ");
        int row=sc.nextInt();
        int col=sc.nextInt();
        if(!gameBoard.placepiece(row,col,player.getPlayingPiece())){
          System.out.println("Cell already occupied!Try again");
          continue;
        }
       if(gameBoard.checkwin(player.getPlayingPiece())){
           gameBoard.printboard();
           System.out.println(player.getName()+" wins");
           gameover=true;
       }
       else if(gameBoard.isfull()){
           gameBoard.printboard();
           System.out.println("It's a draw");
           gameover=true;
       }
       else{
           switchplayer();
       }
    }

}
}
