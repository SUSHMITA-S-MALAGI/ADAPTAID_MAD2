package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class HospitalSignupActivity extends AppCompatActivity {

    private TextInputEditText hospitalNameInput;
    private TextInputEditText registrationInput;
    private TextInputEditText emailInput;
    private TextInputEditText phoneInput;
    private TextInputEditText otpInput;
    private TextInputEditText addressInput;
    private TextInputEditText cityInput;
    private TextInputEditText stateInput;
    private TextInputEditText zipInput;
    private TextInputEditText bedsInput;
    private TextInputEditText icuInput;
    private TextInputEditText websiteInput;
    private TextInputEditText accountInput;
    private TextInputEditText ifscInput;
    private TextInputEditText branchInput;
    private TextInputEditText documentInput;
    private TextInputEditText gstInput;

    private MaterialButton nextButton;
    private MaterialButton backButton;
    private MaterialButton verifyOtpButton;

    private View step1Container;
    private View step2Container;
    private View step3Container;
    private View step4Container;
    private View step5Container;
    private View step6Container;

    private TextView stepTitleText;
    private TextView stepCountText;

    private MaterialCardView[] stepIndicators;
    private int currentStep = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital_signup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupListeners();
        showStep(currentStep);
    }

    private void initializeViews() {
        hospitalNameInput = findViewById(R.id.hospitalNameInput);
        registrationInput = findViewById(R.id.registrationInput);
        emailInput = findViewById(R.id.emailInput);
        phoneInput = findViewById(R.id.phoneInput);
        otpInput = findViewById(R.id.otpInput);
        addressInput = findViewById(R.id.addressInput);
        cityInput = findViewById(R.id.cityInput);
        stateInput = findViewById(R.id.stateInput);
        zipInput = findViewById(R.id.zipInput);
        bedsInput = findViewById(R.id.bedsInput);
        icuInput = findViewById(R.id.icuInput);
        websiteInput = findViewById(R.id.websiteInput);
        accountInput = findViewById(R.id.accountInput);
        ifscInput = findViewById(R.id.ifscInput);
        branchInput = findViewById(R.id.branchInput);
        documentInput = findViewById(R.id.documentInput);
        gstInput = findViewById(R.id.gstInput);

        nextButton = findViewById(R.id.nextButton);
        backButton = findViewById(R.id.backButton);
        verifyOtpButton = findViewById(R.id.verifyOtpButton);

        step1Container = findViewById(R.id.step1Container);
        step2Container = findViewById(R.id.step2Container);
        step3Container = findViewById(R.id.step3Container);
        step4Container = findViewById(R.id.step4Container);
        step5Container = findViewById(R.id.step5Container);
        step6Container = findViewById(R.id.step6Container);

        stepTitleText = findViewById(R.id.stepTitleText);
        stepCountText = findViewById(R.id.stepCountText);

        stepIndicators = new MaterialCardView[]{
                findViewById(R.id.stepIndicator1),
                findViewById(R.id.stepIndicator2),
                findViewById(R.id.stepIndicator3),
                findViewById(R.id.stepIndicator4),
                findViewById(R.id.stepIndicator5),
                findViewById(R.id.stepIndicator6)
        };
    }

    private void setupListeners() {
        nextButton.setOnClickListener(v -> {
            if (validateStep(currentStep)) {
                if (currentStep < 6) {
                    currentStep++;
                    showStep(currentStep);
                } else {
                    completeSignup();
                }
            }
        });

        backButton.setOnClickListener(v -> {
            if (currentStep > 1) {
                currentStep--;
                showStep(currentStep);
            } else {
                finish();
            }
        });

        verifyOtpButton.setOnClickListener(v -> {
            if (emailInput.getText() == null || emailInput.getText().toString().trim().isEmpty()) {
                emailInput.setError(getString(R.string.empty_field));
            } else {
                Toast.makeText(this, getString(R.string.verify_otp) + " sent", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showStep(int step) {
        step1Container.setVisibility(step == 1 ? View.VISIBLE : View.GONE);
        step2Container.setVisibility(step == 2 ? View.VISIBLE : View.GONE);
        step3Container.setVisibility(step == 3 ? View.VISIBLE : View.GONE);
        step4Container.setVisibility(step == 4 ? View.VISIBLE : View.GONE);
        step5Container.setVisibility(step == 5 ? View.VISIBLE : View.GONE);
        step6Container.setVisibility(step == 6 ? View.VISIBLE : View.GONE);

        String title;
        switch (step) {
            case 2:
                title = getString(R.string.step_contact);
                break;
            case 3:
                title = getString(R.string.step_address);
                break;
            case 4:
                title = getString(R.string.step_medical);
                break;
            case 5:
                title = getString(R.string.step_bank);
                break;
            case 6:
                title = getString(R.string.step_documents);
                break;
            default:
                title = getString(R.string.step_hospital_info);
        }

        stepTitleText.setText(title);
        stepCountText.setText(getString(R.string.step_count, step, 6));
        nextButton.setText(step == 6 ? getString(R.string.continue_text) : getString(R.string.next));

        for (int i = 0; i < stepIndicators.length; i++) {
            boolean active = (i + 1) == step;
            stepIndicators[i].setCardBackgroundColor(getResources().getColor(active ? android.R.color.holo_blue_dark : android.R.color.white, null));
            TextView label = stepIndicators[i].findViewById(R.id.stepIndicatorText);
            label.setTextColor(getResources().getColor(active ? android.R.color.white : android.R.color.darker_gray, null));
        }
    }

    private boolean validateStep(int step) {
        switch (step) {
            case 1:
                return validateField(hospitalNameInput) & validateField(registrationInput);
            case 2:
                return validateField(emailInput) & validateField(phoneInput);
            case 3:
                return validateField(addressInput) & validateField(cityInput) & validateField(stateInput) & validateField(zipInput);
            case 4:
                return validateField(bedsInput) & validateField(icuInput) & validateField(websiteInput);
            case 5:
                return validateField(accountInput) & validateField(ifscInput) & validateField(branchInput);
            case 6:
                return validateField(documentInput) & validateField(gstInput);
            default:
                return false;
        }
    }

    private boolean validateField(TextInputEditText field) {
        if (field.getText() == null || field.getText().toString().trim().isEmpty()) {
            field.setError(getString(R.string.empty_field));
            return false;
        }
        return true;
    }

    private void completeSignup() {
        String hospitalName = hospitalNameInput.getText().toString().trim();
        Toast.makeText(this, getString(R.string.signup_success), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(HospitalSignupActivity.this, HospitalDashboardActivity.class);
        intent.putExtra("HOSPITAL_NAME", hospitalName);
        startActivity(intent);
        finish();
    }
}
