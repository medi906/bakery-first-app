package com.example.coursework;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.Set;

public class SignupActivity extends AppCompatActivity {
    EditText etFullName, etEmail, etPassword, etConfirmPassword;
    Button btnSignup, btnAlreadySignedUp;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignup = findViewById(R.id.btnSignup);
        btnAlreadySignedUp = findViewById(R.id.btnAlreadySignedUp);

        sharedPreferences = getSharedPreferences("user_prefs", Context.MODE_PRIVATE);

        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = etFullName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String confirmPassword = etConfirmPassword.getText().toString().trim();

                if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(SignupActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    Toast.makeText(SignupActivity.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                Set<String> users = sharedPreferences.getStringSet("users", new HashSet<String>());
                if (users.contains(email)) {
                    Toast.makeText(SignupActivity.this, "User already exists", Toast.LENGTH_SHORT).show();
                } else {
                    Set<String> newUsers = new HashSet<String>(users);
                    newUsers.add(email);
                    sharedPreferences.edit().putStringSet("users", newUsers).apply();
                    sharedPreferences.edit().putString(email + "_password", password).apply();
                    Toast.makeText(SignupActivity.this, "Account successfully created", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });

        btnAlreadySignedUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}


