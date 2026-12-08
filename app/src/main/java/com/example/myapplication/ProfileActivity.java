
package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    EditText etProfileName, etProfileEmail;
    Button btnSaveProfile, btnProfileBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etProfileName = findViewById(R.id.etProfileName);
        etProfileEmail = findViewById(R.id.etProfileEmail);

        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnProfileBack = findViewById(R.id.btnProfileBack);

        // Save Profile
        btnSaveProfile.setOnClickListener(v -> {

            String name = etProfileName.getText().toString().trim();
            String email = etProfileEmail.getText().toString().trim();

            if (name.isEmpty()) {
                etProfileName.setError("Enter your name");
            }
            else if (email.isEmpty()) {
                etProfileEmail.setError("Enter your email");
            }
            else {
                Toast.makeText(this,
                        "Profile saved successfully!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Back to Dashboard
        btnProfileBack.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ProfileActivity.this,
                    DashboardActivity.class
            );
            startActivity(intent);
            finish();
        });
    }
}
