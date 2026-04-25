package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.example.adaptaid.utils.CartManager;

public class CheckoutActivity extends AppCompatActivity {

    private TextInputEditText patientNameInput, addressInput;
    private Spinner paymentMethodSpinner;
    private Button confirmOrderButton;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_checkout);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupPaymentSpinner();
        setupListeners();
    }

    private void initializeViews() {
        patientNameInput = findViewById(R.id.patientNameInput);
        addressInput = findViewById(R.id.addressInput);
        paymentMethodSpinner = findViewById(R.id.paymentMethodSpinner);
        confirmOrderButton = findViewById(R.id.confirmOrderButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupPaymentSpinner() {
        String[] paymentMethods = {"Select Payment Method", "UPI", "Credit Card", "Debit Card", "Cash on Delivery"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, paymentMethods);
        paymentMethodSpinner.setAdapter(adapter);
    }

    private void setupListeners() {
        confirmOrderButton.setOnClickListener(v -> handleCheckout());
        backButton.setOnClickListener(v -> finish());
    }

    private void handleCheckout() {
        String patientName = patientNameInput.getText() != null ? patientNameInput.getText().toString().trim() : "";
        String address = addressInput.getText() != null ? addressInput.getText().toString().trim() : "";
        String paymentMethod = paymentMethodSpinner.getSelectedItem().toString();

        if (patientName.isEmpty()) {
            patientNameInput.setError("Patient name is required");
            return;
        }

        if (address.isEmpty()) {
            addressInput.setError("Address is required");
            return;
        }

        if (paymentMethod.equals("Select Payment Method")) {
            Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            return;
        }

        // Order placed successfully
        Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_SHORT).show();

        // Clear cart
        CartManager.getInstance().clearCart();

        // Navigate back to home
        Intent intent = new Intent(CheckoutActivity.this, PatientHomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
