package com.example.appof25102026;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class SignUp extends AppCompatActivity {

    private FirebaseAuth auth;                                    // NEW: field

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);

        auth = FirebaseAuth.getInstance();                        // NEW: get the service

        EditText etUsernameSignUp = findViewById(R.id.etUsernameSignUp);
        EditText etPasswordSignUp = findViewById(R.id.etPasswordSignUp);
        EditText etConfirmPasswordSignUp = findViewById(R.id.etConfirmPasswordSignUp);
        Button btnSignUp = findViewById(R.id.btnSignUp);

        btnSignUp.setOnClickListener(v -> {
            String email = etUsernameSignUp.getText().toString().trim();   // renamed: it's an email now
            String pass = etPasswordSignUp.getText().toString().trim();
            String confirm = etConfirmPasswordSignUp.getText().toString().trim();

            if (email.isEmpty()) {
                etUsernameSignUp.setError("Required field");
                return;
            }
            if (pass.length() < 6) {
                etPasswordSignUp.setError("At least 6 characters");
                return;
            }
            if (!pass.equals(confirm)) {
                etConfirmPasswordSignUp.setError("Passwords don't match");
                return;
            }

            // NEW: create the user in Firebase instead of the Intent extras
            auth.createUserWithEmailAndPassword(email, pass)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                startActivity(new Intent(SignUp.this, OppListActivity.class));
                                finish();
                            } else {
                                Toast.makeText(SignUp.this,
                                        task.getException().getMessage(),
                                        Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}