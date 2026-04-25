package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HospitalDashboardActivity extends AppCompatActivity {

    private TextView welcomeText;
    private TextView dashboardSubtitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital_dashboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        welcomeText = findViewById(R.id.welcomeText);
        dashboardSubtitle = findViewById(R.id.dashboardSubtitle);

        Intent intent = getIntent();
        String hospitalName = intent.getStringExtra("HOSPITAL_NAME");
        if (hospitalName == null || hospitalName.isEmpty()) {
            hospitalName = getString(R.string.hospital_name);
        }

        welcomeText.setText(getString(R.string.welcome_back, hospitalName));
        dashboardSubtitle.setText(getString(R.string.dashboard_subtitle));
    }
}
