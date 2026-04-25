package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptaid.adapters.ProductAdapter;
import com.example.adaptaid.models.ProductModel;

import java.util.ArrayList;

public class HospitalProductsActivity extends AppCompatActivity {

    private RecyclerView productRecyclerView;
    private ImageButton backButton, cartButton;
    private TextView hospitalNameText;
    private ArrayList<ProductModel> productList;
    private ProductAdapter adapter;
    private int hospitalId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hospital_products);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        getIntentData();
        setupRecyclerView();
        loadProductsByHospital(hospitalId);
        setupListeners();
    }

    private void initializeViews() {
        productRecyclerView = findViewById(R.id.productRecyclerView);
        backButton = findViewById(R.id.backButton);
        cartButton = findViewById(R.id.cartButton);
        hospitalNameText = findViewById(R.id.hospitalNameText);
    }

    private void getIntentData() {
        Intent intent = getIntent();
        hospitalId = intent.getIntExtra("HOSPITAL_ID", 1);
        String hospitalName = intent.getStringExtra("HOSPITAL_NAME");
        hospitalNameText.setText(hospitalName != null ? hospitalName : "Hospital Details");
    }

    private void setupRecyclerView() {
        productList = new ArrayList<>();
        adapter = new ProductAdapter(this, productList);
        productRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        productRecyclerView.setAdapter(adapter);
    }

    private void loadProductsByHospital(int hospitalId) {
        productList.clear();

        // Dummy data based on hospital
        if (hospitalId == 1) {
            productList.add(new ProductModel(1, "Prosthetic Arm", "1,50,000", 1));
            productList.add(new ProductModel(2, "Prosthetic Leg", "2,00,000", 1));
            productList.add(new ProductModel(3, "Below Knee Prosthetic", "1,80,000", 1));
        } else if (hospitalId == 2) {
            productList.add(new ProductModel(4, "Advanced Prosthetic Arm", "2,50,000", 2));
            productList.add(new ProductModel(5, "Carbon Fiber Leg", "3,50,000", 2));
            productList.add(new ProductModel(6, "Prosthetic Knee", "1,20,000", 2));
        } else if (hospitalId == 3) {
            productList.add(new ProductModel(7, "Standard Prosthetic Arm", "1,00,000", 3));
            productList.add(new ProductModel(8, "Standard Prosthetic Leg", "1,50,000", 3));
        } else if (hospitalId == 4) {
            productList.add(new ProductModel(9, "Affordable Prosthetic Arm", "80,000", 4));
            productList.add(new ProductModel(10, "Affordable Prosthetic Leg", "1,20,000", 4));
        } else {
            productList.add(new ProductModel(11, "Premium Prosthetic Arm", "3,00,000", 5));
            productList.add(new ProductModel(12, "Premium Prosthetic Leg", "4,00,000", 5));
        }

        adapter.notifyDataSetChanged();
    }

    private void setupListeners() {
        backButton.setOnClickListener(v -> finish());
        cartButton.setOnClickListener(v -> {
            Intent intent = new Intent(HospitalProductsActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }
}
