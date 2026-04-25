package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptaid.adapters.HospitalAdapter;
import com.example.adaptaid.models.HospitalModel;

import java.util.ArrayList;

public class PatientHomeActivity extends AppCompatActivity {

    private RecyclerView hospitalRecyclerView;
    private EditText searchBar;
    private ImageButton cartButton;
    private ArrayList<HospitalModel> hospitalList;
    private HospitalAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patient_home);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupRecyclerView();
        loadDummyData();
        setupListeners();
    }

    private void initializeViews() {
        hospitalRecyclerView = findViewById(R.id.hospitalRecyclerView);
        searchBar = findViewById(R.id.searchBar);
        cartButton = findViewById(R.id.cartButton);
    }

    private void setupRecyclerView() {
        hospitalList = new ArrayList<>();
        adapter = new HospitalAdapter(this, hospitalList);
        hospitalRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        hospitalRecyclerView.setAdapter(adapter);
    }

    private void loadDummyData() {
        hospitalList.add(new HospitalModel(1, "XYZ Hospital", "5 lakhs"));
        hospitalList.add(new HospitalModel(2, "ABC Hospital", "6.5 lakhs"));
        hospitalList.add(new HospitalModel(3, "City Hospital", "8 lakhs"));
        hospitalList.add(new HospitalModel(4, "General Hospital", "4.5 lakhs"));
        hospitalList.add(new HospitalModel(5, "Advanced Medical Center", "7 lakhs"));
        adapter.notifyDataSetChanged();
    }

    private void setupListeners() {
        cartButton.setOnClickListener(v -> {
            Intent intent = new Intent(PatientHomeActivity.this, CartActivity.class);
            startActivity(intent);
        });

        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            String query = searchBar.getText().toString().toLowerCase();
            filterHospitals(query);
            return true;
        });
    }

    private void filterHospitals(String query) {
        ArrayList<HospitalModel> filteredList = new ArrayList<>();
        for (HospitalModel hospital : hospitalList) {
            if (hospital.getName().toLowerCase().contains(query)) {
                filteredList.add(hospital);
            }
        }
        adapter = new HospitalAdapter(this, filteredList);
        hospitalRecyclerView.setAdapter(adapter);

        if (filteredList.isEmpty()) {
            Toast.makeText(this, "No hospitals found", Toast.LENGTH_SHORT).show();
        }
    }
}
