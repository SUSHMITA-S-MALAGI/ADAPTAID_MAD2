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

public class NgoSignupActivity extends AppCompatActivity {

    private TextInputEditText ngoNameInput, registrationInput, causeInput, emailInput, passwordInput;
    private MaterialButton signupButton, backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ngo_signup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupListeners();
    }

    private void initializeViews() {
        ngoNameInput = findViewById(R.id.ngoNameInput);
        registrationInput = findViewById(R.id.registrationInput);
        causeInput = findViewById(R.id.causeInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        signupButton = findViewById(R.id.signupButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupListeners() {
        signupButton.setOnClickListener(v -> handleSignup());
        backButton.setOnClickListener(v -> finish());
    }

    private void handleSignup() {
        String ngoName = ngoNameInput.getText().toString().trim();
        String registration = registrationInput.getText().toString().trim();
        String cause = causeInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        if (ngoName.isEmpty() || registration.isEmpty() || cause.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, getString(R.string.empty_field), Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidEmail(email)) {
            emailInput.setError(getString(R.string.invalid_email));
            return;
        }

        if (password.length() < 6) {
            passwordInput.setError(getString(R.string.invalid_password));
            return;
        }

        Toast.makeText(NgoSignupActivity.this, "NGO account created!", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(NgoSignupActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
