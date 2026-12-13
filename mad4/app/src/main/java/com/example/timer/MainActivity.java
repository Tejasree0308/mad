
        package com.example.timer;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final long DELAY_MS = 1000L;

    private TextView counterValue;
    private Button startButton;
    private Button stopButton;

    private int counter = 0;
    private boolean isRunning = false;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable counterRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isRunning) {
                return;
            }
            counter++;
            counterValue.setText(String.valueOf(counter));
            handler.postDelayed(this, DELAY_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        counterValue = findViewById(R.id.bvalue);
        startButton = findViewById(R.id.bstart);
        stopButton = findViewById(R.id.bstop);

        startButton.setOnClickListener(v -> {
            if (!isRunning) {
                isRunning = true;
                handler.removeCallbacks(counterRunnable);
                handler.postDelayed(counterRunnable, DELAY_MS);
            }
        });

        stopButton.setOnClickListener(v -> stopCounter());
    }

    private void stopCounter() {
        isRunning = false;
        handler.removeCallbacks(counterRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCounter();
    }
}