package com.example.adaptaid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptaid.adapters.CartAdapter;
import com.example.adaptaid.models.CartModel;
import com.example.adaptaid.utils.CartManager;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartUpdateListener {

    private RecyclerView cartRecyclerView;
    private TextView totalPriceText, emptyCartText;
    private Button checkoutButton;
    private ImageButton backButton;
    private CartAdapter adapter;
    private ArrayList<CartModel> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupRecyclerView();
        updateCartUI();
        setupListeners();
    }

    private void initializeViews() {
        cartRecyclerView = findViewById(R.id.cartRecyclerView);
        totalPriceText = findViewById(R.id.totalPriceText);
        emptyCartText = findViewById(R.id.emptyCartText);
        checkoutButton = findViewById(R.id.checkoutButton);
        backButton = findViewById(R.id.backButton);
    }

    private void setupRecyclerView() {
        cartItems = CartManager.getInstance().getCartItems();
        adapter = new CartAdapter(this, cartItems, this);
        cartRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartRecyclerView.setAdapter(adapter);
    }

    private void updateCartUI() {
        if (cartItems.isEmpty()) {
            emptyCartText.setVisibility(android.view.View.VISIBLE);
            cartRecyclerView.setVisibility(android.view.View.GONE);
            totalPriceText.setText("Total: ₹0");
            checkoutButton.setEnabled(false);
        } else {
            emptyCartText.setVisibility(android.view.View.GONE);
            cartRecyclerView.setVisibility(android.view.View.VISIBLE);
            updateTotalPrice();
            checkoutButton.setEnabled(true);
        }
    }

    private void updateTotalPrice() {
        double total = CartManager.getInstance().getTotalPrice();
        totalPriceText.setText(String.format("Total: ₹%.2f", total));
    }

    private void setupListeners() {
        backButton.setOnClickListener(v -> finish());
        checkoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public void onCartUpdated() {
        adapter.notifyDataSetChanged();
        updateTotalPrice();
        if (cartItems.isEmpty()) {
            updateCartUI();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        cartItems = CartManager.getInstance().getCartItems();
        adapter = new CartAdapter(this, cartItems, this);
        cartRecyclerView.setAdapter(adapter);
        updateCartUI();
    }
}
