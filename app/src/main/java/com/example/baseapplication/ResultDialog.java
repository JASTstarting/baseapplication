package com.example.baseapplication;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

public class ResultDialog extends Dialog {

    private final String message;
    private final PlayingField playingField;

    public ResultDialog(@NonNull Context context, String message, PlayingField playingField) {
        super(context);
        this.message = message;
        this.playingField = playingField;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_dialog);

        TextView messageText = findViewById(R.id.messageText);
        Button startAgainButton = findViewById(R.id.startAgainButton);
        Button finishGameButton = findViewById(R.id.finishGameButton);

        messageText.setText(message);

        startAgainButton.setOnClickListener(v -> {
            playingField.restartMatch();
            dismiss();
        });

        finishGameButton.setOnClickListener(v -> {
            playingField.finishGame();
            dismiss();
        });
    }
}