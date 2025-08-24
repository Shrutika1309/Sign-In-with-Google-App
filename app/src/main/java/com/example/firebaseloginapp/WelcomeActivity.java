package com.example.firebaseloginapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class WelcomeActivity extends AppCompatActivity {

    TextView welcomeText;
    ImageView userPhoto;
    Button logOutButton;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        welcomeText = findViewById(R.id.welcomeText);
        userPhoto = findViewById(R.id.userPhotoImageView);
        logOutButton = findViewById(R.id.logOutButton);

        mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();

        if (user != null) {
            welcomeText.setText("Welcome, " + user.getDisplayName());
            if (user.getPhotoUrl() != null) {
                // Load profile photo using Glide
                Glide.with(this).load(user.getPhotoUrl()).into(userPhoto);
                userPhoto.setVisibility(ImageView.VISIBLE);
            }
        } else {
            welcomeText.setText("User not found");
        }

        logOutButton.setOnClickListener(v -> {
            mAuth.signOut();
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
