package com.example.appof25102026;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class SignIn extends AppCompatActivity {
    private MaterialCheckBox cbRememberMe;
    private static final String PREFS_NAME = "login_prefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_REMEMBER = "remember_me";

    private SharedPreferences prefs;
    private EditText inputUsernameSignIn, inputPasswordSignIn;
    private TextView noAccSignIn;
    private Button btnSignIn;
    private FirebaseAuth auth;                                              // NEW

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // NEW: a signed-in user skips this screen
        auth = FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
            startActivity(new Intent(SignIn.this, OppListActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_sign_in);
        inputUsernameSignIn = findViewById(R.id.inputUsernameSignIn);
        inputPasswordSignIn = findViewById(R.id.inputPasswordSignIn);
        noAccSignIn = findViewById(R.id.noAccSignIn);
        btnSignIn = findViewById(R.id.btnSignIn);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        loadCredentials();

        // REMOVED: savedUser / savedPass / expectedUser / expectedPass.
        // Firebase now checks the details, so nothing is compared locally.

        btnSignIn.setOnClickListener(v -> {
            String email = inputUsernameSignIn.getText().toString().trim();   // it's an email now
            String pass = inputPasswordSignIn.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // NEW: Firebase checks the email and password
            auth.signInWithEmailAndPassword(email, pass)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                if (cbRememberMe.isChecked()) {
                                    saveCredentials(email, pass);
                                }
                                startActivity(new Intent(SignIn.this, OppListActivity.class));
                                finish();
                            } else {
                                Toast.makeText(SignIn.this,
                                        task.getException().getMessage(),
                                        Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        });

        noAccSignIn.setOnClickListener(v -> {
            startActivity(new Intent(this, SignUp.class));
            finish();
        });

        cbRememberMe.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!isChecked && prefs.getBoolean(KEY_REMEMBER, false)) {
                showForgetSnackbar();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void saveCredentials(String username, String password) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_PASSWORD, password);
        editor.putBoolean(KEY_REMEMBER, true);
        editor.apply();
    }

    private void loadCredentials() {
        boolean remember = prefs.getBoolean(KEY_REMEMBER, false);

        if (remember) {
            inputUsernameSignIn.setText(prefs.getString(KEY_USERNAME, ""));
            inputPasswordSignIn.setText(prefs.getString(KEY_PASSWORD, ""));
            cbRememberMe.setChecked(true);
        }
    }

    private void showForgetSnackbar() {
        Snackbar snackbar = Snackbar.make(
                findViewById(android.R.id.content),
                "Forget the saved login details?",
                Snackbar.LENGTH_LONG);

        snackbar.setAction("Yes, forget", v -> clearCredentials());

        snackbar.addCallback(new Snackbar.Callback() {
            @Override
            public void onDismissed(Snackbar sb, int event) {
                if (event != DISMISS_EVENT_ACTION) {
                    cbRememberMe.setChecked(true);
                }
            }
        });

        snackbar.show();
    }

    private void clearCredentials() {
        prefs.edit().clear().apply();
    }
}