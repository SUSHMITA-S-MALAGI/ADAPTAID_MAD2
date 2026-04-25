package com.example.adaptaid;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PatientDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patient_dashboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.dashboardRoot), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView welcomeText = findViewById(R.id.welcomeText);
        TextView subtitleText = findViewById(R.id.subtitleText);

        String patientName = getIntent().getStringExtra("PATIENT_NAME");
        if (patientName == null || patientName.isEmpty()) {
            patientName = getString(R.string.user);
        }

        welcomeText.setText(getString(R.string.welcome_back, patientName));
        subtitleText.setText(getString(R.string.patient_dashboard_subtitle));
    }
}
