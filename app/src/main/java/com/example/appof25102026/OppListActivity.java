package com.example.appof25102026;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.appof25102026.adapter.OpportunityAdapter;
import com.example.appof25102026.databinding.ActivityOppListBinding;
import com.example.appof25102026.model.Opportunity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class OppListActivity extends AppCompatActivity {
    private ActivityOppListBinding binding;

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
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference opportunitiesRef = database.getReference("opportunities");

        ArrayList<Opportunity> opportunities = new ArrayList<>();
        opportunities.add(new Opportunity("First", "3.10", 3));
        opportunities.add(new Opportunity("Second", "3.10", 2));
        opportunities.add(new Opportunity("Third", "3.10", 1));
        opportunities.add(new Opportunity("Fourth", "3.10", 4));
        opportunities.add(new Opportunity("Fifth", "3.10", 5));

        opportunitiesRef.child("opp1").setValue(new Opportunity("First", "3.10", 3));
        opportunitiesRef.child("opp2").setValue(new Opportunity("Second", "3.10", 2));
        opportunitiesRef.child("opp3").setValue(new Opportunity("Third", "3.10", 1));
        opportunitiesRef.child("opp4").setValue(new Opportunity("Fourth", "3.10", 4));
        opportunitiesRef.child("opp5").setValue(new Opportunity("Fifth", "3.10", 5));

        OpportunityAdapter adapter = new OpportunityAdapter(this, opportunities);
        binding.lvItems.setAdapter(adapter);
    }
}