package com.example.khayyamabbasi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class DashboardActivity extends AppCompatActivity {

    private TextView welcomeText;
    private Button scanButton, profileButton, historyButton, logoutButton;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        auth = FirebaseAuth.getInstance();
        initializeViews();
        setupUserInfo();
        setupClickListeners();
    }

    private void initializeViews() {
        welcomeText = findViewById(R.id.welcomeText);
        scanButton = findViewById(R.id.scanButton);
        profileButton = findViewById(R.id.profileButton);
        historyButton = findViewById(R.id.historyButton);
        logoutButton = findViewById(R.id.logoutButton);
    }

    private void setupUserInfo() {
        FirebaseUser currentUser = auth.getCurrentUser();
        if (currentUser != null) {
            welcomeText.setText("Welcome, " + (currentUser.getDisplayName() != null ? currentUser.getDisplayName() : "User"));
        } else {
            // If no user, go back to login
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }
    }

    private void setupClickListeners() {
        scanButton.setOnClickListener(v -> {
            // Start camera/scan activity
            Toast.makeText(this, "Scan Feature Coming Soon", Toast.LENGTH_SHORT).show();
        });

        profileButton.setOnClickListener(v -> {
            // Start profile activity
            Toast.makeText(this, "Profile Feature Coming Soon", Toast.LENGTH_SHORT).show();
        });

        historyButton.setOnClickListener(v -> {
            // Start history activity
            Toast.makeText(this, "History Feature Coming Soon", Toast.LENGTH_SHORT).show();
        });

        logoutButton.setOnClickListener(v -> {
            auth.signOut();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    @Override
    public void onBackPressed() {
        // Exit app when back pressed from dashboard
        finishAffinity();
    }
}