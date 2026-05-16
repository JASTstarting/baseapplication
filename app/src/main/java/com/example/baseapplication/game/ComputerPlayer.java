package com.example.baseapplication.game;

import java.util.List;
import java.util.Random;

/**
 * Отвечает за выбор хода компьютера.
 * Два режима: лёгкий и сложный.
 */
public class ComputerPlayer {

    private final boolean hardMode;
    private final Random random;
    private final GameLogic gameLogic;

    public ComputerPlayer(boolean hardMode, GameLogic gameLogic) {
        this.hardMode = hardMode;
        this.random = new Random();
        this.gameLogic = gameLogic;
    }

    /**
     * Выбирает лучший ход в зависимости от уровня сложности.
     */
    public int getMove() {
        if (hardMode) {
            return getBestMove();
        } else {
            return getRandomMove();
        }
    }

    private int getRandomMove() {
        List<Integer> available = gameLogic.getAvailableMoves();
        if (available.isEmpty()) return -1;
        return available.get(random.nextInt(available.size()));
    }

    private int getBestMove() {
        int[] board = gameLogic.getBoardCopy();
        int bestScore = Integer.MIN_VALUE;
        int bestMove = -1;

        for (int i = 0; i < 9; i++) {
            if (board[i] == GameState.EMPTY) {
                board[i] = GameState.PLAYER_TWO;
                int score = minimax(board, 0, false);
                board[i] = GameState.EMPTY;

                if (score > bestScore) {
                    bestScore = score;
                    bestMove = i;
                }
            }
        }
        return bestMove;
    }

    private int minimax(int[] board, int depth, boolean isMaximizing) {
        if (checkWinnerForBoard(board, GameState.PLAYER_TWO)) return 10 - depth;
        if (checkWinnerForBoard(board, GameState.PLAYER_ONE)) return depth - 10;
        if (isBoardFull(board)) return 0;

        int bestScore;
        if (isMaximizing) {
            bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == GameState.EMPTY) {
                    board[i] = GameState.PLAYER_TWO;
                    int score = minimax(board, depth + 1, false);
                    board[i] = GameState.EMPTY;
                    bestScore = Math.max(score, bestScore);
                }
            }
        } else {
            bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 9; i++) {
                if (board[i] == GameState.EMPTY) {
                    board[i] = GameState.PLAYER_ONE;
                    int score = minimax(board, depth + 1, true);
                    board[i] = GameState.EMPTY;
                    bestScore = Math.min(score, bestScore);
                }
            }
        }
        return bestScore;
    }

    private boolean checkWinnerForBoard(int[] board, int player) {
        return GameState.checkWinner(board, player);
    }

    private boolean isBoardFull(int[] board) {
        for (int cell : board) {
            if (cell == GameState.EMPTY) return false;
        }
        return true;
    }
}