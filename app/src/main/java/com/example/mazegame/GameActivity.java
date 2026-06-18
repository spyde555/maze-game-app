package com.example.mazegame;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/** Room screen. Renders the current room and four edge buttons. */
public class GameActivity extends AppCompatActivity {

    private Button btnLeft, btnRight, btnUp, btnDown;
    private TextView txtInfo;
    private final GameState state = GameState.get();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        btnLeft  = findViewById(R.id.btnLeft);
        btnRight = findViewById(R.id.btnRight);
        btnUp    = findViewById(R.id.btnUp);
        btnDown  = findViewById(R.id.btnDown);
        txtInfo  = findViewById(R.id.txtInfo);

        btnLeft.setOnClickListener(v  -> attemptMove(Maze.LEFT));
        btnRight.setOnClickListener(v -> attemptMove(Maze.RIGHT));
        btnUp.setOnClickListener(v    -> attemptMove(Maze.UP));
        btnDown.setOnClickListener(v  -> attemptMove(Maze.DOWN));

        render();
    }

    private void attemptMove(int direction) {
        boolean moved = state.move(direction);
        if (!moved) return; // invalid move -> blocked, nothing happens

        if (state.finished()) {                      // entered a room with value 0
            startActivity(new Intent(this, ResultActivity.class));
            finish();                                // remove room screen from back stack
            return;
        }
        render();                                    // immediately show the new room
    }

    /** Redraw the current room: info text + button colour/state. */
    private void render() {
        Maze m = state.maze();
        int r = state.row(), c = state.col();

        txtInfo.setText("Room  (row " + r + ", col " + c + ")\n"
                + "value (debug): " + m.valueAt(r, c));

        setButton(btnLeft,  m.canMove(r, c, Maze.LEFT));
        setButton(btnRight, m.canMove(r, c, Maze.RIGHT));
        setButton(btnUp,    m.canMove(r, c, Maze.UP));
        setButton(btnDown,  m.canMove(r, c, Maze.DOWN));
    }

    /** Green + clickable when available, gray + disabled when not. */
    private void setButton(Button b, boolean available) {
        b.setEnabled(available);
        int color = available ? Color.parseColor("#4CAF50")   // green
                : Color.parseColor("#9E9E9E");   // gray
        b.setBackgroundTintList(ColorStateList.valueOf(color));
    }
}