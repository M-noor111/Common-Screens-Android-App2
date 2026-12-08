package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    EditText etName, etRegEmail, etRegPassword, etConfirmPassword;
    Button btnCreateAccount;
    TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        etName = findViewById(R.id.etName);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnCreateAccount.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etRegEmail.getText().toString().trim();
            String password = etRegPassword.getText().toString();
            String confirm = etConfirmPassword.getText().toString();

            if (name.isEmpty()) {
                etName.setError("Enter your name");
            } else if (email.isEmpty() ||
                    !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etRegEmail.setError("Enter a valid email");
            } else if (password.length() < 6) {
                etRegPassword.setError("Password must be at least 6 characters");
            } else if (!password.equals(confirm)) {
                etConfirmPassword.setError("Passwords do not match");
            } else {
                Toast.makeText(this,
                        "Registration successful!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        tvBackToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    RegistrationActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
