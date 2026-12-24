package com.example.appof25102026;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.appof25102026.databinding.ActivityAddOppBinding;
import com.example.appof25102026.model.Opportunity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class AddOppActivity extends AppCompatActivity {

    private  ActivityAddOppBinding binding;
    private DatabaseReference opportunitiesRef;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddOppBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        FirebaseDatabase database = FirebaseDatabase.getInstance();
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

        opportunitiesRef = database.getReference("users")
                .child(uid)
                .child("opportunities");

        binding.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveOpportunity();
            }
        });
    }

    private void saveOpportunity() {
        String name = binding.etName.getText().toString().trim();
        String date = binding.etDate.getText().toString().trim();
        String numberText = binding.etNumber.getText().toString().trim();

        if (name.isEmpty() || date.isEmpty() || numberText.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int number = Integer.parseInt(numberText);

        Opportunity opportunity = new Opportunity(name, date, number);
        opportunitiesRef.push().setValue(opportunity);
        finish();
    }

}