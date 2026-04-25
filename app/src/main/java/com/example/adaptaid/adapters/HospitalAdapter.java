package com.example.adaptaid.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptaid.R;
import com.example.adaptaid.HospitalProductsActivity;
import com.example.adaptaid.models.HospitalModel;

import java.util.ArrayList;

public class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.ViewHolder> {

    private ArrayList<HospitalModel> hospitalList;
    private Context context;

    public HospitalAdapter(Context context, ArrayList<HospitalModel> hospitalList) {
        this.context = context;
        this.hospitalList = hospitalList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_hospital, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        HospitalModel hospital = hospitalList.get(position);
        holder.hospitalName.setText(hospital.getName());
        holder.hospitalPrice.setText(hospital.getPrice());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, HospitalProductsActivity.class);
            intent.putExtra("HOSPITAL_ID", hospital.getId());
            intent.putExtra("HOSPITAL_NAME", hospital.getName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return hospitalList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView hospitalName, hospitalPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            hospitalName = itemView.findViewById(R.id.hospitalName);
            hospitalPrice = itemView.findViewById(R.id.hospitalPrice);
        }
    }
}
