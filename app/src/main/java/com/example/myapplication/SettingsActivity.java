
package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class SettingsActivity extends AppCompatActivity {

    SwitchCompat switchNotifications, switchDarkMode;
    Button btnSettingsBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        btnSettingsBack = findViewById(R.id.btnSettingsBack);

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Notifications Enabled",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Notifications Disabled",
                        Toast.LENGTH_SHORT).show();
            }
        });

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Dark Mode Selected",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Light Mode Selected",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnSettingsBack.setOnClickListener(v -> {
            Intent intent = new Intent(
                    SettingsActivity.this,
                    DashboardActivity.class
            );
            startActivity(intent);
            finish();
        });
    }
}
