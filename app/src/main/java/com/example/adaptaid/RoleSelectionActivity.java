package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class RoleSelectionActivity extends AppCompatActivity {

    private MaterialCardView patientCard, hospitalCard, manufacturerCard, ngoCard;
    private MaterialButton backButton;
    private TextView titleText;
    private String type = "SIGNUP"; // Default to signup

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_role_selection);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get the type from Intent (SIGNUP or LOGIN)
        Intent intent = getIntent();
        type = intent.getStringExtra("TYPE");
        if (type == null) {
            type = "SIGNUP";
        }

        initializeViews();
        setTitle();
        setupListeners();
    }

    private void initializeViews() {
        patientCard = findViewById(R.id.patientCard);
        hospitalCard = findViewById(R.id.hospitalCard);
        manufacturerCard = findViewById(R.id.manufacturerCard);
        ngoCard = findViewById(R.id.ngoCard);
        backButton = findViewById(R.id.backButton);
        titleText = findViewById(R.id.titleText);
    }

    private void setTitle() {
        if ("LOGIN".equals(type)) {
            titleText.setText(R.string.log_in_as);
        } else {
            titleText.setText(R.string.sign_up_as);
        }
    }

    private void setupListeners() {
        patientCard.setOnClickListener(v -> navigateToRole("PATIENT"));
        hospitalCard.setOnClickListener(v -> navigateToRole("HOSPITAL"));
        manufacturerCard.setOnClickListener(v -> navigateToRole("MANUFACTURER"));
        ngoCard.setOnClickListener(v -> navigateToRole("NGO"));
        backButton.setOnClickListener(v -> finish());
    }

    private void navigateToRole(String role) {
        Intent intent = new Intent();
        intent.putExtra("TYPE", type);
        intent.putExtra("ROLE", role);

        Class<?> targetActivity = null;

        if ("SIGNUP".equals(type)) {
            switch (role) {
                case "PATIENT":
                    targetActivity = PatientSignupActivity.class;
                    break;
                case "HOSPITAL":
                    targetActivity = HospitalSignupActivity.class;
                    break;
                case "MANUFACTURER":
                    targetActivity = ManufacturerSignupActivity.class;
                    break;
                case "NGO":
                    targetActivity = NgoSignupActivity.class;
                    break;
            }
        } else if ("LOGIN".equals(type)) {
            switch (role) {
                case "PATIENT":
                    targetActivity = PatientLoginActivity.class;
                    break;
                case "HOSPITAL":
                    targetActivity = HospitalLoginActivity.class;
                    break;
                case "MANUFACTURER":
                    targetActivity = ManufacturerLoginActivity.class;
                    break;
                case "NGO":
                    targetActivity = NgoLoginActivity.class;
                    break;
            }
        }

        if (targetActivity != null) {
            intent.setClass(RoleSelectionActivity.this, targetActivity);
            startActivity(intent);
        }
    }
}
