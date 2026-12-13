
        package com.example.wallpaper;

import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {

    private Button changeWallpaperBtn;
    private Timer myTimer;
    private WallpaperManager wpm;
    private int id = 1;
    private boolean isRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        wpm = WallpaperManager.getInstance(this);
        changeWallpaperBtn = findViewById(R.id.btn_click);

        changeWallpaperBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!isRunning) {
                    isRunning = true;
                    changeWallpaperBtn.setEnabled(false);
                    Toast.makeText(MainActivity.this, "Auto wallpaper started", Toast.LENGTH_SHORT).show();
                    startWallpaperTimer();
                }
            }
        });
    }

    private void startWallpaperTimer() {
        if (myTimer != null) {
            myTimer.cancel();
        }
        myTimer = new Timer();

        myTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                int drawableResId;
                switch (id) {
                    case 1:
                        drawableResId = R.drawable.one;
                        id = 2;
                        break;
                    case 2:
                        drawableResId = R.drawable.two;
                        id = 3;
                        break;
                    case 3:
                        drawableResId = R.drawable.three;
                        id = 4;
                        break;
                    case 4:
                        drawableResId = R.drawable.four;
                        id = 5;
                        break;
                    case 5:
                    default:
                        drawableResId = R.drawable.five;
                        id = 1;
                        break;
                }

                Drawable drawable = ContextCompat.getDrawable(MainActivity.this, drawableResId);
                if (drawable instanceof BitmapDrawable) {
                    Bitmap wallpaper = ((BitmapDrawable) drawable).getBitmap();
                    try {
                        wpm.setBitmap(wallpaper);
                    } catch (IOException e) {
                        e.printStackTrace();
                        runOnUiThread(() -> Toast.makeText(
                                MainActivity.this,
                                "Failed to set wallpaper",
                                Toast.LENGTH_SHORT
                        ).show());
                    }
                }
            }
        }, 0, 30000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (myTimer != null) {
            myTimer.cancel();
            myTimer = null;
        }
    }
}