package org.example;

public class GameBoard {
    private PlayingPiece[][] board;
    private static  final int size=3;

    public GameBoard(){
        board=new PlayingPiece[size][size];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=PlayingPiece.EMPTY;
            }
        }
    }
    public boolean placepiece(int row,int col,PlayingPiece playingPiece){
        if(board[row][col]==PlayingPiece.EMPTY){
            board[row][col]=playingPiece;
            return true;
        }
        return false;
    }
    public void printboard(){
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j].getSymbol());
                if (j < size - 1) System.out.print("|");
            }
            System.out.println();
            if (i < size - 1) {
                for (int k = 0; k < size; k++) {
                    System.out.print("--");
                    if (k < size - 1) System.out.print("+");
                }
                System.out.println();
            }
        }
    }
    public boolean isfull(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j]==PlayingPiece.EMPTY){
                    return false;
                }
            }

        }
        return true;
    }
    public boolean checkwin(PlayingPiece playingPiece){
        //check for rows
        for(int i=0;i<size;i++){
            if(board[i][0]==playingPiece && board[i][1]==playingPiece && board[i][2]==playingPiece){
                return true;
            }
        }
        //check for columns
        for(int j=0;j<size;j++){
            if(board[0][j]==playingPiece && board[1][j]==playingPiece && board[2][j]==playingPiece){
                return true;
            }
        }
        //check for diagonals
        if(board[0][0]==playingPiece && board[1][1]==playingPiece && board[2][2]==playingPiece){
            return true;
        }
        if(board[0][2]==playingPiece && board[1][1]==playingPiece && board[2][0]==playingPiece){
            return true;
        }
        return false;
    }
}
