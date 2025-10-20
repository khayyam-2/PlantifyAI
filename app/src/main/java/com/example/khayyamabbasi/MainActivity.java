package com.example.khayyamabbasi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

/**
 * MainActivity.java
 * Handles user authentication state and navigation between Login, Register, and User Profile.
 */
public class MainActivity extends AppCompatActivity {

    // UI Components
    private MaterialCardView loginCard, registerCard, welcomeCard, userInfoCard;
    private MaterialButton logoutBtn;
    private TextView userStatusText, tvUserName, tvUserEmail;

    // Firebase
    private FirebaseAuth auth;
    private DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Firebase setup
        auth = FirebaseAuth.getInstance();
        dbRef = FirebaseDatabase.getInstance().getReference("Users");

        // Initialize views
        initializeViews();

        // Setup animations
        setupAnimations();

        // Setup listeners
        setupClickListeners();

        // Check user login status
        checkUserStatus();
    }

    private void initializeViews() {
        welcomeCard = findViewById(R.id.welcomeCard);
        loginCard = findViewById(R.id.loginCard);
        registerCard = findViewById(R.id.registerCard);
        userInfoCard = findViewById(R.id.userInfoCard);
        logoutBtn = findViewById(R.id.btnLogout);
        userStatusText = findViewById(R.id.userStatusText);
        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
    }

    private void setupAnimations() {
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);

        welcomeCard.startAnimation(fadeIn);
        loginCard.startAnimation(slideUp);

        registerCard.postDelayed(() -> {
            Animation slideUpDelayed = AnimationUtils.loadAnimation(this, R.anim.slide_up);
            registerCard.startAnimation(slideUpDelayed);
        }, 200);
    }

    private void checkUserStatus() {
        FirebaseUser currentUser = auth.getCurrentUser();
        if (currentUser != null) {
            // USER IS LOGGED IN - REDIRECT TO DASHBOARD
            redirectToDashboard(currentUser);
        } else {
            showLoggedOutUI();
        }
    }

    private void redirectToDashboard(FirebaseUser currentUser) {
        // Instead of showing user info in MainActivity, redirect to a proper Dashboard
        Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
        startActivity(intent);
        finish(); // Close MainActivity so user can't go back to it with back button
    }

    private void showLoggedInUI() {
        loginCard.setVisibility(View.GONE);
        registerCard.setVisibility(View.GONE);
        userInfoCard.setVisibility(View.VISIBLE);
        logoutBtn.setVisibility(View.VISIBLE);

        userStatusText.setText(getString(R.string.logged_in_user));
        userStatusText.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_check_circle, 0, 0, 0);

        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        userInfoCard.startAnimation(slideUp);
    }

    private void showLoggedOutUI() {
        loginCard.setVisibility(View.VISIBLE);
        registerCard.setVisibility(View.VISIBLE);
        userInfoCard.setVisibility(View.GONE);
        logoutBtn.setVisibility(View.GONE);

        userStatusText.setText(getString(R.string.guest_user));
        userStatusText.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_person_outline, 0, 0, 0);
    }

    private void loadUserData(String userId) {
        dbRef.child(userId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    User user = snapshot.getValue(User.class);
                    if (user != null) {
                        tvUserName.setText(user.getName() != null ? user.getName() : getString(R.string.user_name_placeholder));
                        tvUserEmail.setText(user.getEmail() != null ? user.getEmail() : getString(R.string.email_placeholder));
                    }
                } else {
                    tvUserName.setText(getString(R.string.user_name_placeholder));
                    tvUserEmail.setText(getString(R.string.email_placeholder));
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(MainActivity.this, "Error loading user data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupClickListeners() {
        loginCard.setOnClickListener(v -> {
            animateCardClick(loginCard);
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
        });

        registerCard.setOnClickListener(v -> {
            animateCardClick(registerCard);
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });

        logoutBtn.setOnClickListener(v -> showLogoutDialog());
    }

    private void animateCardClick(View view) {
        view.animate()
                .scaleX(0.95f)
                .scaleY(0.95f)
                .setDuration(100)
                .withEndAction(() -> view.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(100)
                        .start())
                .start();
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_logout_title)
                .setMessage(R.string.dialog_logout_message)
                .setPositiveButton(R.string.btn_logout, (dialog, which) -> performLogout())
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    private void performLogout() {
        auth.signOut();
        Toast.makeText(this, R.string.logout_success, Toast.LENGTH_SHORT).show();
        showLoggedOutUI();

        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);
        loginCard.startAnimation(fadeIn);
        registerCard.startAnimation(fadeIn);
    }

    @Override
    protected void onResume() {
        super.onResume();
        checkUserStatus();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.exit_app)
                .setMessage(R.string.exit_app_message)
                .setPositiveButton(R.string.btn_exit, (dialog, which) -> finishAffinity())
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }
}