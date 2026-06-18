package com.example.mazegame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

/** Start screen / main menu. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart  = findViewById(R.id.btnStart);
        Button btnResume = findViewById(R.id.btnResume);

        // Start -> fresh game from the start room
        btnStart.setOnClickListener(v -> {
            GameState.get().newGame();
            startActivity(new Intent(this, GameActivity.class));
        });

        // Resume -> continue current position (only visible if a game is in progress)
        btnResume.setOnClickListener(v ->
                startActivity(new Intent(this, GameActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        Button btnResume = findViewById(R.id.btnResume);
        btnResume.setVisibility(GameState.get().inProgress() ? View.VISIBLE : View.GONE);
    }
}