package com.example.baseapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText playerOne, playerTwo;
    private RadioGroup gameModeGroup, difficultyGroup;
    private LinearLayout difficultyLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playerOne = findViewById(R.id.playerOne);
        playerTwo = findViewById(R.id.playerTwo);
        gameModeGroup = findViewById(R.id.gameModeGroup);
        difficultyGroup = findViewById(R.id.difficultyGroup);
        difficultyLayout = findViewById(R.id.difficultyLayout);
        Button startGameButton = findViewById(R.id.startGameButton);

        gameModeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.modeComputer) {
                playerTwo.setVisibility(View.GONE);
                difficultyLayout.setVisibility(View.VISIBLE);
            } else {
                playerTwo.setVisibility(View.VISIBLE);
                difficultyLayout.setVisibility(View.GONE);
            }
        });

        startGameButton.setOnClickListener(v -> {
            String playerOneName = playerOne.getText().toString().trim();
            String playerTwoName = playerTwo.getText().toString().trim();

            boolean isComputerMode = gameModeGroup.getCheckedRadioButtonId() == R.id.modeComputer;

            if (playerOneName.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        getString(R.string.enter_first_player_name),
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isComputerMode && playerTwoName.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        getString(R.string.enter_second_player_name),
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (isComputerMode) {
                playerTwoName = getString(R.string.computer_name);
            }

            boolean isHardMode = isComputerMode &&
                    difficultyGroup.getCheckedRadioButtonId() == R.id.hardMode;

            Intent intent = new Intent(MainActivity.this, PlayingField.class);
            intent.putExtra("playerOne", playerOneName);
            intent.putExtra("playerTwo", playerTwoName);
            intent.putExtra("isComputerMode", isComputerMode);
            intent.putExtra("isHardMode", isHardMode);
            startActivity(intent);
        });
    }
}