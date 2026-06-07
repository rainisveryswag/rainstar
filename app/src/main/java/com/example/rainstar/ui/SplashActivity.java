package com.example.rainstar.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.rainstar.R;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.img_main_logo);

        // Combined animation: spin + scale + fade
        logo.animate()
                .rotationBy(720)
                .scaleX(1.2f).scaleY(1.2f)
                .alpha(0.2f)
                .setDuration(3000)
                .withEndAction(() -> {
                    startActivity(new Intent(this, MainActivity.class));
                    finish();
                });
    }
}
