package com.example.baseapplication.game;

import java.util.ArrayList;
import java.util.List;

/**
 * Вся игровая логика: проверка победы, ничьей, доступность клетки.
 */
public class GameLogic {

    private int[] board;

    public GameLogic() {
        board = new int[9];
    }

    /**
     * Проверяет, свободна ли клетка.
     */
    public boolean isCellEmpty(int position) {
        return board[position] == GameState.EMPTY;
    }

    /**
     * Совершает ход. Предполагается, что клетка уже проверена через isCellEmpty().
     */
    public void makeMove(int position, int player) {
        board[position] = player;
    }

    /**
     * Проверяет победил ли указанный игрок.
     */
    public boolean checkWinner(int player) {
        return GameState.checkWinner(board, player);
    }

    /**
     * Проверяет, заполнена ли доска полностью.
     */
    public boolean isBoardFull() {
        for (int cell : board) {
            if (cell == GameState.EMPTY) return false;
        }
        return true;
    }

    /**
     * Возвращает копию доски (для минимакса).
     */
    public int[] getBoardCopy() {
        return board.clone();
    }

    /**
     * Сбрасывает доску для новой игры.
     */
    public void reset() {
        board = new int[9];
    }

    /**
     * Возвращает список свободных клеток.
     */
    public List<Integer> getAvailableMoves() {
        List<Integer> moves = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            if (board[i] == GameState.EMPTY) {
                moves.add(i);
            }
        }
        return moves;
    }
}