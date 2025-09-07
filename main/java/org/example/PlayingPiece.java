package org.example;

public enum PlayingPiece {
    X('X'),
    O('O'),
    A('A'),
    B('B'),
    C('C'),
    EMPTY(' ');

    private final char symbol;


    PlayingPiece(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;

    }
}
