package com.example.baseapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.baseapplication.game.ComputerPlayer;
import com.example.baseapplication.game.GameLogic;
import com.example.baseapplication.game.GameState;

public class PlayingField extends AppCompatActivity {

    private GameLogic gameLogic;
    private ComputerPlayer computerPlayer;

    private int activePlayer = GameState.PLAYER_ONE;
    private boolean isComputerMode = false;
    private boolean gameOver = false;
    private String namePlayerOne, namePlayerTwo;

    private int scorePlayerOne = 0;
    private int scorePlayerTwo = 0;

    private final ImageView[] images = new ImageView[9];
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playing_field);

        gameLogic = new GameLogic();

        TextView playerOneName = findViewById(R.id.playerOnaName);
        TextView playerTwoName = findViewById(R.id.playerTwoName);

        namePlayerOne = getIntent().getStringExtra("playerOne");
        namePlayerTwo = getIntent().getStringExtra("playerTwo");
        isComputerMode = getIntent().getBooleanExtra("isComputerMode", false);
        boolean isHardMode = getIntent().getBooleanExtra("isHardMode", false);

        playerOneName.setText(namePlayerOne);
        playerTwoName.setText(namePlayerTwo);

        if (isComputerMode) {
            computerPlayer = new ComputerPlayer(isHardMode, gameLogic);
        }

        initImages();
        updatePlayerTurnUI();
    }

    private void initImages() {
        int[] imageIds = {
                R.id.image1, R.id.image2, R.id.image3,
                R.id.image4, R.id.image5, R.id.image6,
                R.id.image7, R.id.image8, R.id.image9
        };

        for (int i = 0; i < 9; i++) {
            images[i] = findViewById(imageIds[i]);
            final int index = i;
            images[i].setOnClickListener(v -> {
                if (!gameOver && gameLogic.isCellEmpty(index)) {
                    if (activePlayer == GameState.PLAYER_ONE || !isComputerMode) {
                        performAction(index);
                    }
                }
            });
        }
    }

    private void performAction(int position) {
        int currentPlayer = activePlayer;

        gameLogic.makeMove(position, currentPlayer);

        ImageView imageView = images[position];
        imageView.setBackgroundResource(R.drawable.white_box);
        imageView.setScaleType(ImageView.ScaleType.CENTER);

        if (currentPlayer == GameState.PLAYER_ONE) {
            imageView.setImageResource(R.drawable.ximage);
        } else {
            imageView.setImageResource(R.drawable.oimage);
        }

        if (gameLogic.checkWinner(currentPlayer)) {
            gameOver = true;

            if (currentPlayer == GameState.PLAYER_ONE) {
                scorePlayerOne++;
            } else {
                scorePlayerTwo++;
            }
            updateScoreUI();

            String winner = (currentPlayer == GameState.PLAYER_ONE) ? namePlayerOne : namePlayerTwo;
            showResult(getString(R.string.player_wins, winner));
            return;
        }

        if (gameLogic.isBoardFull()) {
            gameOver = true;
            showResult(getString(R.string.draw));
            return;
        }

        activePlayer = (activePlayer == GameState.PLAYER_ONE) ? GameState.PLAYER_TWO : GameState.PLAYER_ONE;
        updatePlayerTurnUI();

        if (isComputerMode && activePlayer == GameState.PLAYER_TWO && !gameOver) {
            handler.postDelayed(this::computerMove, 600);
        }
    }

    private void computerMove() {
        if (gameOver || activePlayer != GameState.PLAYER_TWO) return;

        int move = computerPlayer.getMove();
        if (move != -1) {
            performAction(move);
        }
    }

    private void updatePlayerTurnUI() {
        LinearLayout playerOneLayout = findViewById(R.id.playerOneLayout);
        LinearLayout playerTwoLayout = findViewById(R.id.playerTwoLayout);

        if (activePlayer == GameState.PLAYER_ONE) {
            playerOneLayout.setBackgroundResource(R.drawable.black_border);
            playerTwoLayout.setBackgroundResource(R.drawable.white_box);
        } else {
            playerTwoLayout.setBackgroundResource(R.drawable.black_border);
            playerOneLayout.setBackgroundResource(R.drawable.white_box);
        }
    }

    private void updateScoreUI() {
        TextView scoreOne = findViewById(R.id.scoreOne);
        TextView scoreTwo = findViewById(R.id.scoreTwo);
        scoreOne.setText(String.valueOf(scorePlayerOne));
        scoreTwo.setText(String.valueOf(scorePlayerTwo));
    }

    private void showResult(String message) {
        ResultDialog dialog = new ResultDialog(this, message, this);
        dialog.setCancelable(false);
        dialog.show();
    }

    public void restartMatch() {
        gameLogic.reset();
        activePlayer = GameState.PLAYER_ONE;
        gameOver = false;

        for (ImageView img : images) {
            img.setImageResource(R.drawable.white_box);
        }

        updatePlayerTurnUI();
    }

    public void finishGame() {
        finish();
    }
}