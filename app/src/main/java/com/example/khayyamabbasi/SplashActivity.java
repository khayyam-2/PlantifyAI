package com.example.khayyamabbasi;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 3000; // 3 seconds

    private CardView logoCard;
    private TextView appTitle, appSubtitle, versionText;
    private ProgressBar progressBar;
    private View topCircle, bottomCircle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Hide action bar for full-screen experience
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        Log.d("SplashDebug", "SplashActivity created");

        initViews();
        startAnimations();

        // Navigate after delay
        new Handler().postDelayed(this::navigateToNext, SPLASH_DELAY);
    }

    private void initViews() {
        logoCard = findViewById(R.id.logoCard);
        appTitle = findViewById(R.id.appTitle);
        appSubtitle = findViewById(R.id.appSubtitle);
        progressBar = findViewById(R.id.progressBar);
        versionText = findViewById(R.id.versionText);
        topCircle = findViewById(R.id.topCircle);
        bottomCircle = findViewById(R.id.bottomCircle);

        // Initial states
        logoCard.setAlpha(0f);
        appTitle.setAlpha(0f);
        appSubtitle.setAlpha(0f);
        progressBar.setAlpha(0f);
        versionText.setAlpha(0f);
    }

    private void startAnimations() {
        // Rotate top circle infinitely
        topCircle.animate()
                .rotation(360f)
                .setDuration(20000)
                .withEndAction(() -> {
                    topCircle.setRotation(0f);
                    startAnimations(); // Loop
                })
                .start();

        // Scale bottom circle
        bottomCircle.animate()
                .scaleX(1.2f).scaleY(1.2f)
                .setDuration(3000)
                .withEndAction(() -> bottomCircle.animate()
                        .scaleX(1f).scaleY(1f)
                        .setDuration(3000)
                        .start())
                .start();

        // Logo fade-in
        logoCard.animate()
                .alpha(1f).scaleX(1f).scaleY(1f)
                .setDuration(800)
                .setStartDelay(200)
                .start();

        // Title fade-up
        appTitle.setTranslationY(50f);
        appTitle.animate()
                .alpha(1f).translationY(0)
                .setDuration(600)
                .setStartDelay(600)
                .start();

        // Subtitle fade-up
        appSubtitle.setTranslationY(50f);
        appSubtitle.animate()
                .alpha(1f).translationY(0)
                .setDuration(600)
                .setStartDelay(800)
                .start();

        // Progress bar fade-in
        progressBar.animate()
                .alpha(1f)
                .setDuration(500)
                .setStartDelay(1000)
                .start();

        // Version text fade-in
        versionText.animate()
                .alpha(0.6f)
                .setDuration(500)
                .setStartDelay(1200)
                .start();
    }

    private void navigateToNext() {
        try {
            Log.d("SplashDebug", "Attempting to start MainActivity");

            // THIS IS THE KEY LINE - Change to MainActivity
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);

            Log.d("SplashDebug", "Intent created for MainActivity");
            startActivity(intent);
            Log.d("SplashDebug", "MainActivity started successfully");

            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();

        } catch (Exception e) {
            Log.e("SplashDebug", "Error starting MainActivity: " + e.getMessage());
            e.printStackTrace();

            // Fallback if MainActivity fails
            try {
                Intent fallbackIntent = new Intent(SplashActivity.this, RegisterActivity.class);
                startActivity(fallbackIntent);
                finish();
            } catch (Exception ex) {
                Log.e("SplashDebug", "Fallback also failed: " + ex.getMessage());
            }
        }
    }

    @Override
    public void onBackPressed() {
        // Disable back on splash
    }
}