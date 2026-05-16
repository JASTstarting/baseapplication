package com.example.baseapplication.game;

/**
 * Хранит константы игры и состояние доски.
 */
public class GameState {

    public static final int EMPTY = 0;
    public static final int PLAYER_ONE = 1;   // X
    public static final int PLAYER_TWO = 2;   // O

    // Выигрышные комбинации
    public static final int[][] WIN_COMBINATIONS = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},  // строки
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},  // столбцы
            {0, 4, 8}, {2, 4, 6}               // диагонали
    };

    // Проверка победы
    public static boolean checkWinner(int[] board, int player) {
        for (int[] combo : WIN_COMBINATIONS) {
            if (board[combo[0]] == player &&
                    board[combo[1]] == player &&
                    board[combo[2]] == player) {
                return true;
            }
        }
        return false;
    }
}

