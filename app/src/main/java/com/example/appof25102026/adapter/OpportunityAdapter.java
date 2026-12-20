package com.example.appof25102026.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import com.example.appof25102026.databinding.ItemOpportunityBinding;
import com.example.appof25102026.model.Opportunity;

import java.util.ArrayList;

public class OpportunityAdapter extends ArrayAdapter<Opportunity> {

    public OpportunityAdapter(Context context, ArrayList<Opportunity> opportunities) {
        super(context, 0, opportunities);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ItemOpportunityBinding binding = ItemOpportunityBinding.inflate(
                LayoutInflater.from(getContext()), parent, false);

        Opportunity opportunity = getItem(position);

        binding.tvName.setText(opportunity.getTitle());
        binding.tvDate.setText(opportunity.getDate());
        binding.tvIdNum.setText(String.valueOf(opportunity.getIdNum()));

        return binding.getRoot();
    }
}