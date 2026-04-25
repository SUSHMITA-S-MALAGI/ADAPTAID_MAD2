package com.example.adaptaid.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptaid.R;
import com.example.adaptaid.models.CartModel;
import com.example.adaptaid.utils.CartManager;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private ArrayList<CartModel> cartItems;
    private Context context;
    private OnCartUpdateListener updateListener;

    public interface OnCartUpdateListener {
        void onCartUpdated();
    }

    public CartAdapter(Context context, ArrayList<CartModel> cartItems, OnCartUpdateListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.updateListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CartModel item = cartItems.get(position);
        holder.productName.setText(item.getProductName());
        holder.productPrice.setText("₹" + item.getPrice());
        holder.quantityInput.setText(String.valueOf(item.getQuantity()));

        holder.deleteButton.setOnClickListener(v -> {
            CartManager.getInstance().removeFromCart(item.getProductId());
            cartItems.remove(position);
            notifyItemRemoved(position);
            notifyItemRangeChanged(position, cartItems.size());
            if (updateListener != null) {
                updateListener.onCartUpdated();
            }
        });

        holder.updateButton.setOnClickListener(v -> {
            try {
                int newQuantity = Integer.parseInt(holder.quantityInput.getText().toString());
                if (newQuantity > 0) {
                    CartManager.getInstance().updateQuantity(item.getProductId(), newQuantity);
                    item.setQuantity(newQuantity);
                    notifyItemChanged(position);
                    if (updateListener != null) {
                        updateListener.onCartUpdated();
                    }
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView productName, productPrice;
        EditText quantityInput;
        Button updateButton, deleteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            productName = itemView.findViewById(R.id.cartProductName);
            productPrice = itemView.findViewById(R.id.cartProductPrice);
            quantityInput = itemView.findViewById(R.id.quantityInput);
            updateButton = itemView.findViewById(R.id.updateButton);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
