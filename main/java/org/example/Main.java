package org.example;


import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        Player player1=new Player("Alice",PlayingPiece.X);
        Player player2=new Player("Bob",PlayingPiece.O);

        Deque<Player> players=new ArrayDeque<>();
        players.add(player1);
        players.add(player2);
        GameBoard gameBoard=new GameBoard();
        Game game=new Game(gameBoard,players);
        game.startgame();
        }
    }
