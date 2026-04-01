package com.example.nones_tapcounter;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtScore, txtTimer;
    Button btnTap, btnStart, btnPlayAgain;

    int score = 0;
    int timeLeft = 10;
    boolean isGameRunning = false;
    CountDownTimer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtScore = findViewById(R.id.txtScore);
        txtTimer = findViewById(R.id.txtTimer);
        btnTap = findViewById(R.id.btnTap);
        btnStart = findViewById(R.id.btnStart);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);

        // TAP BUTTON
        btnTap.setOnClickListener(v -> {
            if (isGameRunning) {
                score++;
                txtScore.setText("Score: " + score);
            }
        });

        // START BUTTON
        btnStart.setOnClickListener(v -> startGame());

        // PLAY AGAIN BUTTON
        btnPlayAgain.setOnClickListener(v -> startGame());
    }

    private void startGame() {
        score = 0;
        timeLeft = 10;
        isGameRunning = true;

        txtScore.setText("Score: 0");
        txtTimer.setText("Time: 10");

        btnTap.setEnabled(true);
        btnStart.setVisibility(View.GONE);
        btnPlayAgain.setVisibility(View.GONE);

        timer = new CountDownTimer(10000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft--;
                txtTimer.setText("Time: " + timeLeft);
            }

            @Override
            public void onFinish() {
                isGameRunning = false;
                btnTap.setEnabled(false);
                txtTimer.setText("Time: 0");
                txtScore.setText("Final Score: " + score);

                btnPlayAgain.setVisibility(View.VISIBLE);
                btnStart.setVisibility(View.VISIBLE);
            }
        }.start();
    }
}
