
package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNewPassword, etConfirmNewPassword;
    Button btnSavePassword;
    TextView tvResetBackLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);

        btnSavePassword = findViewById(R.id.btnSavePassword);
        tvResetBackLogin = findViewById(R.id.tvResetBackLogin);

        // Save New Password
        btnSavePassword.setOnClickListener(v -> {

            String password = etNewPassword.getText().toString();
            String confirmPassword =
                    etConfirmNewPassword.getText().toString();

            if (password.length() < 6) {
                etNewPassword.setError(
                        "Password must be at least 6 characters");
            }
            else if (!password.equals(confirmPassword)) {
                etConfirmNewPassword.setError(
                        "Passwords do not match");
            }
            else {
                Toast.makeText(this,
                        "Password reset successful!",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Back to Login
        tvResetBackLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ResetPasswordActivity.this,
                    LoginActivity.class
            );
            startActivity(intent);
            finish();
        });
    }
}
