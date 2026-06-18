package com.example.mazegame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/** Result screen shown after reaching the end room (value 0). */
public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        Button btnPlayAgain = findViewById(R.id.btnPlayAgain);
        Button btnMenu      = findViewById(R.id.btnMenu);

        // Restart / Play again -> new game from the start room
        btnPlayAgain.setOnClickListener(v -> {
            GameState.get().newGame();
            Intent i = new Intent(this, GameActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });

        // Back to menu
        btnMenu.setOnClickListener(v -> {
            Intent i = new Intent(this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}