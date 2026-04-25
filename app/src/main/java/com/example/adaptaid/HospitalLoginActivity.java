package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class HospitalLoginActivity extends AppCompatActivity {

    private TextInputEditText hospitalNameInput, passwordInput;
    private MaterialButton loginButton, backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupListeners();
    }

    private void initializeViews() {
        hospitalNameInput = findViewById(R.id.hospitalNameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupListeners() {
        loginButton.setOnClickListener(v -> handleLogin());
        backButton.setOnClickListener(v -> finish());
    }

    private void handleLogin() {
        String hospitalName = hospitalNameInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (hospitalName.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, getString(R.string.empty_field), Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            passwordInput.setError(getString(R.string.invalid_password));
            return;
        }

        Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(HospitalLoginActivity.this, HospitalDashboardActivity.class);
        intent.putExtra("HOSPITAL_NAME", hospitalName);
        startActivity(intent);
        finish();
    }
}
