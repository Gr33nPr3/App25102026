package com.example.appof25102026;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.annotation.NonNull;

import com.example.appof25102026.adapter.OpportunityAdapter;
import com.example.appof25102026.databinding.ActivityOppListBinding;
import com.example.appof25102026.model.Opportunity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class OppListActivity extends AppCompatActivity {
    private ActivityOppListBinding binding;
    private ArrayList<Opportunity> opportunities;
    private OpportunityAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityOppListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        opportunities = new ArrayList<>();
        adapter = new OpportunityAdapter(this, opportunities);
        binding.lvItems.setAdapter(adapter);

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference opportunitiesRef = database.getReference("opportunities");

        opportunitiesRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                opportunities.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    Opportunity opportunity = child.getValue(Opportunity.class);
                    opportunities.add(opportunity);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(OppListActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}