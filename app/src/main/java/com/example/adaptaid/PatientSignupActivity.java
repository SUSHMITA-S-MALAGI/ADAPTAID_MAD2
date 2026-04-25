package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class PatientSignupActivity extends AppCompatActivity {

    private TextInputEditText patientNameInput;
    private TextInputEditText emailInput;
    private TextInputEditText mobileInput;
    private TextInputEditText otpInput;
    private TextInputEditText passwordInput;
    private TextInputEditText confirmPasswordInput;

    private TextInputEditText dobInput;
    private TextInputEditText genderInput;
    private TextInputEditText addressInput;
    private TextInputEditText cityInput;
    private TextInputEditText stateInput;
    private TextInputEditText pincodeInput;
    private TextInputEditText idProofInput;
    private TextInputEditText amputationTypeInput;

    private TextInputEditText levelInput;
    private TextInputEditText amputationDateInput;
    private TextInputEditText causeInput;
    private TextInputEditText requirementsInput;
    private TextInputEditText prescriptionInput;

    private TextInputEditText incomeInput;
    private TextInputEditText ngoInput;
    private TextInputEditText insuranceInput;

    private TextInputEditText profileUploadInput;
    private TextInputEditText certificationInput;
    private TextInputEditText addressProofInput;
    private TextInputEditText authorizedIdInput;

    private TextInputEditText nfcInput;
    private TextInputEditText linkProfileInput;
    private TextInputEditText repairInput;
    private TextInputEditText deviceVerificationInput;

    private MaterialButton nextButton;
    private MaterialButton backButton;
    private MaterialButton verifyOtpButton;
    private MaterialButton confirmOtpButton;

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
        setContentView(R.layout.activity_patient_signup);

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
        patientNameInput = findViewById(R.id.patientNameInput);
        emailInput = findViewById(R.id.emailInput);
        mobileInput = findViewById(R.id.mobileInput);
        otpInput = findViewById(R.id.otpInput);
        passwordInput = findViewById(R.id.passwordInput);
        confirmPasswordInput = findViewById(R.id.confirmPasswordInput);

        dobInput = findViewById(R.id.dobInput);
        genderInput = findViewById(R.id.genderInput);
        addressInput = findViewById(R.id.addressInput);
        cityInput = findViewById(R.id.cityInput);
        stateInput = findViewById(R.id.stateInput);
        pincodeInput = findViewById(R.id.pincodeInput);
        idProofInput = findViewById(R.id.idProofInput);
        amputationTypeInput = findViewById(R.id.amputationTypeInput);

        levelInput = findViewById(R.id.levelInput);
        amputationDateInput = findViewById(R.id.amputationDateInput);
        causeInput = findViewById(R.id.causeInput);
        requirementsInput = findViewById(R.id.requirementsInput);
        prescriptionInput = findViewById(R.id.prescriptionInput);

        incomeInput = findViewById(R.id.incomeInput);
        ngoInput = findViewById(R.id.ngoInput);
        insuranceInput = findViewById(R.id.insuranceInput);

        profileUploadInput = findViewById(R.id.profileUploadInput);
        certificationInput = findViewById(R.id.certificationInput);
        addressProofInput = findViewById(R.id.addressProofInput);
        authorizedIdInput = findViewById(R.id.authorizedIdInput);

        nfcInput = findViewById(R.id.nfcInput);
        linkProfileInput = findViewById(R.id.linkProfileInput);
        repairInput = findViewById(R.id.repairInput);
        deviceVerificationInput = findViewById(R.id.deviceVerificationInput);

        nextButton = findViewById(R.id.nextButton);
        backButton = findViewById(R.id.backButton);
        verifyOtpButton = findViewById(R.id.verifyOtpButton);
        confirmOtpButton = findViewById(R.id.confirmOtpButton);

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
                    finishSignup();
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
            if (mobileInput.getText() == null || mobileInput.getText().toString().trim().isEmpty()) {
                mobileInput.setError(getString(R.string.empty_field));
            } else {
                Toast.makeText(this, getString(R.string.otp_sent), Toast.LENGTH_SHORT).show();
            }
        });

        confirmOtpButton.setOnClickListener(v -> {
            if (otpInput.getText() == null || otpInput.getText().toString().trim().isEmpty()) {
                otpInput.setError(getString(R.string.empty_field));
            } else {
                Toast.makeText(this, getString(R.string.otp_confirmed), Toast.LENGTH_SHORT).show();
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
                title = getString(R.string.step_personal_info);
                break;
            case 3:
                title = getString(R.string.step_medical_details);
                break;
            case 4:
                title = getString(R.string.step_financial_info);
                break;
            case 5:
                title = getString(R.string.step_verification);
                break;
            case 6:
                title = getString(R.string.step_nfc_linking);
                break;
            default:
                title = getString(R.string.step_account_setup);
        }

        stepTitleText.setText(title);
        stepCountText.setText(getString(R.string.step_count, step, 6));
        nextButton.setText(step == 6 ? getString(R.string.continue_text) : getString(R.string.next));

        for (int i = 0; i < stepIndicators.length; i++) {
            boolean active = (i + 1) == step;
            stepIndicators[i].setCardBackgroundColor(ContextCompat.getColor(this, active ? android.R.color.holo_blue_dark : android.R.color.white));
            TextView label = stepIndicators[i].findViewById(R.id.stepIndicatorText);
            label.setTextColor(ContextCompat.getColor(this, active ? android.R.color.white : android.R.color.darker_gray));
        }
    }

    private boolean validateStep(int step) {
        switch (step) {
            case 1:
                if (!validateField(patientNameInput)) return false;
                if (!validateField(emailInput)) return false;
                if (!validateField(mobileInput)) return false;
                if (!validateField(otpInput)) return false;
                if (!validateField(passwordInput)) return false;
                return validateField(confirmPasswordInput) && passwordInput.getText().toString().trim().equals(confirmPasswordInput.getText().toString().trim());
            case 2:
                return validateField(dobInput) & validateField(genderInput) & validateField(addressInput) & validateField(cityInput) & validateField(stateInput) & validateField(pincodeInput) & validateField(idProofInput) & validateField(amputationTypeInput);
            case 3:
                return validateField(levelInput) & validateField(amputationDateInput) & validateField(causeInput) & validateField(requirementsInput) & validateField(prescriptionInput);
            case 4:
                return validateField(incomeInput) & validateField(ngoInput) & validateField(insuranceInput);
            case 5:
                return validateField(profileUploadInput) & validateField(certificationInput) & validateField(addressProofInput) & validateField(authorizedIdInput);
            case 6:
                return validateField(nfcInput) & validateField(linkProfileInput) & validateField(repairInput) & validateField(deviceVerificationInput);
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

    private void finishSignup() {
        String name = patientNameInput.getText() == null || patientNameInput.getText().toString().trim().isEmpty() ? getString(R.string.user) : patientNameInput.getText().toString().trim();
        Toast.makeText(this, getString(R.string.signup_success), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(PatientSignupActivity.this, PatientDashboardActivity.class);
        intent.putExtra("PATIENT_NAME", name);
        startActivity(intent);
        finish();
    }
}
