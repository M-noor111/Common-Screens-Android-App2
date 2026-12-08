
package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView cardProfile, cardSettings, cardNotifications, cardHelp;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        cardProfile = findViewById(R.id.cardProfile);
        cardSettings = findViewById(R.id.cardSettings);
        cardNotifications = findViewById(R.id.cardNotifications);
        cardHelp = findViewById(R.id.cardHelp);
        btnLogout = findViewById(R.id.btnLogout);

        // Open Profile Screen
        cardProfile.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            );
            startActivity(intent);
        });

        // Open Settings Screen
        cardSettings.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    SettingsActivity.class
            );
            startActivity(intent);
        });

        // Notifications Message
        cardNotifications.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Notifications Selected",
                    Toast.LENGTH_SHORT).show();
        });

        // Help and Support Message
        cardHelp.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Help and Support Selected",
                    Toast.LENGTH_SHORT).show();
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    LoginActivity.class
            );
            startActivity(intent);
            finish();
        });
    }
}
